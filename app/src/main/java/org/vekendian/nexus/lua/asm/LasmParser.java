package org.vekendian.nexus.lua.asm;


import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

import org.vekendian.nexus.lua.LuaLong;
import org.vekendian.nexus.lua.LuaStringHelper4;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.support.LasmCharStream;
import org.vekendian.nexus.lua.support.LasmParseException;
import org.vekendian.nexus.lua.support.LasmToken;
import org.vekendian.nexus.lua.support.LasmTokenImages;
import org.vekendian.nexus.lua.support.LongBitsConstants;


/**
 * JavaCC-style recursive-descent parser for LASM (GameGuardian's Lua assembler listing);
 * builds a {@link LasmBaseHelper} prototype tree. Token kinds index {@link ConstantsA#STRING_ARRAY}.
 */
public class LasmParser extends LasmBase implements LasmTokenImages {
    // Token kinds (see ConstantsA.STRING_ARRAY).
    private static final int T_EOF = 0;
    private static final int T_MOVE = 5;
    private static final int T_LOADK = 6;
    private static final int T_LOADBOOL = 7;
    private static final int T_LOADNIL = 8;
    private static final int T_GETUPVAL = 9;
    private static final int T_GETTABUP = 10;
    private static final int T_GETTABLE = 11;
    private static final int T_SETTABUP = 12;
    private static final int T_SETUPVAL = 13;
    private static final int T_SETTABLE = 14;
    private static final int T_NEWTABLE = 15;
    private static final int T_SELF = 16;
    private static final int T_ADD = 17;
    private static final int T_SUB = 18;
    private static final int T_MUL = 19;
    private static final int T_DIV = 20;
    private static final int T_MOD = 21;
    private static final int T_POW = 22;
    private static final int T_UNM = 23;
    private static final int T_NOT = 24;
    private static final int T_LEN = 25;
    private static final int T_CONCAT = 26;
    private static final int T_JMP = 27;
    private static final int T_EQ = 28;
    private static final int T_LT = 29;
    private static final int T_LE = 30;
    private static final int T_TEST = 31;
    private static final int T_TESTSET = 32;
    private static final int T_CALL = 33;
    private static final int T_TAILCALL = 34;
    private static final int T_RETURN = 35;
    private static final int T_FORLOOP = 36;
    private static final int T_FORPREP = 37;
    private static final int T_TFORCALL = 38;
    private static final int T_TFORLOOP = 39;
    private static final int T_SETLIST = 40;
    private static final int T_CLOSURE = 41;
    private static final int T_VARARG = 42;
    private static final int T_IDIV = 43;
    private static final int T_BNOT = 44;
    private static final int T_BAND = 45;
    private static final int T_BOR = 46;
    private static final int T_BXOR = 47;
    private static final int T_SHL = 48;
    private static final int T_SHR = 49;
    private static final int T_CONST = 50;
    private static final int T_FUNC_REF = 51;
    private static final int T_GOTO_REF = 52;
    private static final int T_OP = 53;
    private static final int T_SET_TOP = 54;
    private static final int T_SKIP_NEXT = 55;
    private static final int T_NIL = 56;
    private static final int T_TRUE = 57;
    private static final int T_FALSE = 58;
    private static final int T_V_NAME = 59;
    private static final int T_SINT = 60;
    private static final int T_NAME = 61;
    private static final int T_SOURCE = 62;
    private static final int T_LINEDEFINED = 63;
    private static final int T_LASTLINEDEFINED = 64;
    private static final int T_NUMPARAMS = 65;
    private static final int T_IS_VARARG = 66;
    private static final int T_MAXSTACKSIZE = 67;
    private static final int T_UPVAL = 68;
    private static final int T_LINE = 69;
    private static final int T_LOCAL = 70;
    private static final int T_END_LOCAL = 71;
    private static final int T_FUNC = 72;
    private static final int T_END = 73;
    private static final int T_EOL = 74;
    private static final int T_RANGE = 75;
    private static final int T_LABEL = 76;
    private static final int T_V = 77;
    private static final int T_U = 78;
    private static final int T_INT = 79;
    private static final int T_HEX = 80;
    private static final int T_STRING = 81;
    private static final int T_FLOAT = 84;
    private static final int T_LBRACKET = 88;
    private static final int T_RBRACKET = 89;

    private static final int TOKEN_KIND_COUNT = 90;
    private static final int CHOICE_POINT_COUNT = 34;

    /** Expected-token bit masks per choice point, for token kinds 0..31, 32..63 and 64..95. */
    private static int[] expectedKindMask0;
    private static int[] expectedKindMask32;
    private static int[] expectedKindMask64;

    public LongBitsConstants tokenSource;

    LasmCharStream charStream;

    public LasmToken dataF;

    public LasmToken nextToken;

    /** Cached kind of the next token, or -1 when not yet fetched. */
    private int nextTokenKind;

    /** Count of consumed tokens; compared against {@link #choicePointGenerations} for error reporting. */
    private int generation;
    private final int[] choicePointGenerations;
    private List expectedSequences;
    private int failedExpectedKind;

    static {
        initExpectedKindMask0();
        initExpectedKindMask32();
        initExpectedKindMask64();
    }

    public LasmParser(InputStream inputStream) {
        this(inputStream, null);
    }

    public LasmParser(InputStream inputStream, String encoding) {
        choicePointGenerations = new int[CHOICE_POINT_COUNT];
        expectedSequences = new ArrayList();
        failedExpectedKind = -1;
        try {
            charStream = new LasmCharStream(inputStream, encoding, 1, 1);
            tokenSource = new LongBitsConstants(charStream);
            dataF = new LasmToken();
            nextTokenKind = -1;
            generation = 0;
            for (int i = 0; i < CHOICE_POINT_COUNT; i++) {
                choicePointGenerations[i] = -1;
            }
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    private int fetchNextTokenKind() {
        LasmToken current = dataF;
        LasmToken next = current.dataF;
        nextToken = next;
        if (next == null) {
            next = tokenSource.getXmBRun2();
            current.dataF = next;
        }
        nextTokenKind = next.intValue;
        return nextTokenKind;
    }

    private int peekTokenKind() {
        return nextTokenKind == -1 ? fetchNextTokenKind() : nextTokenKind;
    }

    private LasmToken consumeToken(int kind) throws LasmParseException {
        LasmToken saved = dataF;
        LasmToken next = saved.dataF;
        if (next == null) {
            next = tokenSource.getXmBRun2();
            saved.dataF = next;
        }
        dataF = next;
        nextTokenKind = -1;
        if (next.intValue == kind) {
            generation++;
            return next;
        }
        dataF = saved;
        failedExpectedKind = kind;
        throw generateParseException();
    }

    /** Records a failed choice point and raises the parse error (never returns normally). */
    private LasmParseException failAt(int choicePoint) throws LasmParseException {
        choicePointGenerations[choicePoint] = generation;
        consumeToken(-1);
        return new LasmParseException();
    }

    private static void initExpectedKindMask0() {
        expectedKindMask0 = new int[]{0, 0, -32, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 256, 67584, 0, 8273920, 58720288, 0, 0, 1879048192, 0, 0, 0, 0, 0, 0, 0, 0, -32, 0};
    }

    private static void initExpectedKindMask32() {
        expectedKindMask32 = new int[]{0, 0, 2359295, 0, 251920384, 117702656, 134217728, 134217728, 1048576, 16777216, 0, 0, 0, 0, 0, 8388608, 64, 0, 0, 256000, 4096, 134217728, 176, 0, 0, 138412032, 138412032, 1028, 0, 0, 134217728, 537395200, 2359295, 0};
    }

    private static void initExpectedKindMask64() {
        expectedKindMask64 = new int[]{1024, 16, 4192, 256, 1286144, 1277952, 24576, 8192, 4096, 131072, 4192, 128, 128, 128, 4192, 0, 0, 0, 2048, 0, 0, 8192, 0, 0, 2048, 8192, 8192, 0, 2048, 2048, 8192, 0, 0, 128};
    }

    private static boolean startsStatement(int kind) {
        return kind == T_OP || kind == T_LABEL || kind == T_LINE || kind == T_LOCAL
                || (kind >= T_MOVE && kind <= T_SHR);
    }

    /** Parses a function body: header directives, upvalues, statements and nested .func blocks. */
    public final LasmFunction parseFunction() throws LasmParseException {
        LasmFunction function = new LasmFunction();
        consumeToken(T_SOURCE);
        consumeToken(T_STRING);
        function.luaString2 = LasmBase.parseStringLiteral(dataF);
        consumeToken(T_EOL);
        consumeToken(T_LINEDEFINED);
        consumeToken(T_INT);
        function.intValue10 = LasmBase.parseInt(dataF);
        consumeToken(T_EOL);
        consumeToken(T_LASTLINEDEFINED);
        consumeToken(T_INT);
        function.intValue11 = LasmBase.parseInt(dataF);
        consumeToken(T_EOL);
        consumeToken(T_NUMPARAMS);
        consumeToken(T_INT);
        function.intValue12 = LasmBase.parseIntUpTo(dataF, 255);
        consumeToken(T_EOL);
        consumeToken(T_IS_VARARG);
        consumeToken(T_INT);
        function.intValue13 = LasmBase.parseIntUpTo(dataF, 255);
        consumeToken(T_EOL);
        consumeToken(T_MAXSTACKSIZE);
        consumeToken(T_INT);
        function.setMaxStackSize(dataF);
        consumeToken(T_EOL);
        while (peekTokenKind() == T_UPVAL) {
            parseUpvalueDeclaration(function);
        }
        choicePointGenerations[1] = generation;
        do {
            parseStatement(function);
        } while (startsStatement(peekTokenKind()));
        choicePointGenerations[2] = generation;
        while (peekTokenKind() == T_FUNC) {
            parseNestedFunction(function);
        }
        choicePointGenerations[3] = generation;
        return function.finish();
    }

    /** Parses a jump target: {@code GOTO[ sint ]} or a label name. */
    public final LasmToken parseJumpTarget() throws LasmParseException {
        int kind = peekTokenKind();
        if (kind == T_GOTO_REF) {
            consumeToken(T_GOTO_REF);
            LasmToken offsetToken = consumeToken(T_SINT);
            consumeToken(T_RBRACKET);
            return offsetToken;
        }
        if (kind == T_LABEL) {
            return consumeToken(T_LABEL);
        }
        throw failAt(8);
    }

    /** Parses a nested {@code .func name ... .end} block and registers it in {@code function}. */
    public final void parseNestedFunction(LasmFunction function) throws LasmParseException {
        consumeToken(T_FUNC);
        LasmToken nameToken = consumeToken(T_NAME);
        consumeToken(T_EOL);
        function.addFunction(nameToken, parseFunction());
        consumeToken(T_END);
        consumeToken(T_EOL);
    }

    /** Parses a constant literal: {@code CONST[ n ]}, nil, true, false, integer, hex/float number or string. */
    public final LuaValue parseConstant() throws LasmParseException {
        int kind = peekTokenKind();
        switch (kind) {
            case T_CONST: {
                consumeToken(T_CONST);
                consumeToken(T_LBRACKET);
                consumeToken(T_INT);
                LasmConstOperand constant = new LasmConstOperand(dataF);
                consumeToken(T_RBRACKET);
                return constant;
            }
            case T_NIL:
                consumeToken(T_NIL);
                return LuaValue.LUA_VALUE5;
            case T_TRUE:
                consumeToken(T_TRUE);
                return LuaValue.LUA_BOOLEAN;
            case T_FALSE:
                consumeToken(T_FALSE);
                return LuaValue.LUA_BOOLEAN2;
            case T_INT:
                consumeToken(T_INT);
                return LuaLong.getXmI2(LasmBase.parseLong(dataF));
            case T_HEX:
            case T_FLOAT:
                consumeToken(kind);
                return LasmBase.parseLuaNumber(dataF);
            case T_STRING:
                consumeToken(T_STRING);
                return LasmBase.parseStringLiteral(dataF);
            default:
                throw failAt(5);
        }
    }

    /** Parses one statement: any number of directives (.line, .local, labels) followed by one instruction. */
    public final void parseStatement(LasmFunction function) throws LasmParseException {
        int kind = peekTokenKind();
        while (kind == T_LINE || kind == T_LOCAL || kind == T_LABEL) {
            if (kind == T_LINE) {
                consumeToken(T_LINE);
                consumeToken(T_INT);
                function.setCurrentLine(dataF);
                parseEndLocals(function, 0);
                choicePointGenerations[13] = generation;
            } else if (kind == T_LOCAL) {
                consumeToken(T_LOCAL);
                LasmRegisterOperand register = parseRegister();
                consumeToken(T_STRING);
                function.beginLocal(register, dataF);
                parseEndLocals(function, 0);
                choicePointGenerations[12] = generation;
            } else {
                consumeToken(T_LABEL);
                function.defineLabel(dataF);
                parseEndLocals(function, 0);
                choicePointGenerations[11] = generation;
            }
            kind = peekTokenKind();
        }
        choicePointGenerations[10] = generation;
        parseInstruction(function, kind);
    }

    /** Consumes the end of line and any following {@code .end local vN "name"} lines. */
    private void parseEndLocals(LasmFunction function, int pcOffset) throws LasmParseException {
        while (true) {
            consumeToken(T_EOL);
            if (peekTokenKind() != T_END_LOCAL) {
                return;
            }
            consumeToken(T_END_LOCAL);
            LasmRegisterOperand register = parseRegister();
            consumeToken(T_STRING);
            function.endLocal(register, dataF, pcOffset);
        }
    }

    private void parseInstruction(LasmFunction function, int kind) throws LasmParseException {
        LasmToken opToken;
        LuaValue operandA = null;
        LuaValue operandB = null;
        LuaValue operandC = null;
        LasmToken argToken = null;
        LasmToken argToken2 = null;
        switch (kind) {
            case T_OP: // OP[ n ] 0x...
                consumeToken(T_OP);
                consumeToken(T_LBRACKET);
                opToken = consumeToken(T_INT);
                consumeToken(T_RBRACKET);
                argToken = consumeToken(T_HEX);
                break;
            case T_MOVE:
            case T_UNM:
            case T_NOT:
            case T_LEN:
            case T_BNOT:
                opToken = consumeToken(kind);
                operandA = parseRegister();
                operandB = parseRegister();
                break;
            case T_LOADK:
                opToken = consumeToken(T_LOADK);
                operandA = parseRegister();
                operandB = parseConstant();
                break;
            case T_LOADBOOL:
                opToken = consumeToken(T_LOADBOOL);
                operandA = parseRegister();
                argToken = consumeToken(T_INT);
                if (peekTokenKind() == T_SKIP_NEXT) {
                    argToken2 = consumeToken(T_SKIP_NEXT);
                } else {
                    choicePointGenerations[15] = generation;
                }
                break;
            case T_LOADNIL:
            case T_TFORCALL: {
                opToken = consumeToken(kind);
                LasmRegisterOperand first = parseRegister();
                consumeToken(T_RANGE);
                LasmRegisterOperand last = parseRegister();
                LasmBase.checkRegisterRange(first, last, opToken.intValue == T_TFORCALL ? 2 : 0);
                operandA = first;
                operandB = last;
                break;
            }
            case T_GETUPVAL:
            case T_SETUPVAL:
                opToken = consumeToken(kind);
                operandA = parseRegister();
                operandB = parseUpvalue();
                break;
            case T_GETTABUP:
                opToken = consumeToken(T_GETTABUP);
                operandA = parseRegister();
                operandB = parseUpvalue();
                operandC = parseRkOperand();
                break;
            case T_GETTABLE:
            case T_SELF:
                opToken = consumeToken(kind);
                operandA = parseRegister();
                operandB = parseRegister();
                operandC = parseRkOperand();
                break;
            case T_SETTABUP:
                opToken = consumeToken(T_SETTABUP);
                operandA = parseUpvalue();
                operandB = parseRkOperand();
                operandC = parseRkOperand();
                break;
            case T_SETTABLE:
            case T_ADD:
            case T_SUB:
            case T_MUL:
            case T_DIV:
            case T_MOD:
            case T_POW:
            case T_IDIV:
            case T_BAND:
            case T_BOR:
            case T_BXOR:
            case T_SHL:
            case T_SHR:
                opToken = consumeToken(kind);
                operandA = parseRegister();
                operandB = parseRkOperand();
                operandC = parseRkOperand();
                break;
            case T_NEWTABLE:
                opToken = consumeToken(T_NEWTABLE);
                operandA = parseRegister();
                argToken = consumeToken(T_INT);
                argToken2 = consumeToken(T_INT);
                break;
            case T_CONCAT: {
                opToken = consumeToken(T_CONCAT);
                LasmRegisterOperand target = parseRegister();
                LasmRegisterOperand first = parseRegister();
                consumeToken(T_RANGE);
                LasmRegisterOperand last = parseRegister();
                LasmBase.checkRegisterRange(first, last, 0);
                operandA = target;
                operandB = first;
                operandC = last;
                break;
            }
            case T_JMP: {
                opToken = consumeToken(T_JMP);
                int next = peekTokenKind();
                if (next == T_V_NAME || next == T_V) {
                    operandA = parseRegister();
                } else {
                    choicePointGenerations[21] = generation;
                }
                argToken = parseJumpTarget();
                break;
            }
            case T_EQ:
            case T_LT:
            case T_LE:
                opToken = consumeToken(kind);
                argToken = consumeToken(T_INT);
                operandA = parseRkOperand();
                operandB = parseRkOperand();
                break;
            case T_TEST:
                opToken = consumeToken(T_TEST);
                operandA = parseRegister();
                argToken = consumeToken(T_INT);
                break;
            case T_TESTSET:
                opToken = consumeToken(T_TESTSET);
                operandA = parseRegister();
                operandB = parseRegister();
                argToken = consumeToken(T_INT);
                break;
            case T_CALL: {
                // CALL vA [.. vB] (SET_TOP | vA .. vC)
                opToken = consumeToken(T_CALL);
                LasmRegisterOperand callee = parseRegister();
                LasmRegisterOperand lastArg = null;
                if (peekTokenKind() == T_RANGE) {
                    consumeToken(T_RANGE);
                    lastArg = parseRegister();
                    LasmBase.checkRegisterRange(callee, lastArg, 0);
                } else {
                    choicePointGenerations[24] = generation;
                }
                operandA = callee;
                operandB = lastArg;
                int next = peekTokenKind();
                if (next == T_SET_TOP) {
                    argToken = consumeToken(T_SET_TOP);
                } else if (next == T_V_NAME || next == T_V) {
                    LasmBase.requireSameRegister(callee, parseRegister());
                    consumeToken(T_RANGE);
                    LasmRegisterOperand lastResult = parseRegister();
                    LasmBase.checkRegisterRange(callee, lastResult, 0);
                    operandC = lastResult;
                } else {
                    choicePointGenerations[26] = generation;
                }
                break;
            }
            case T_TAILCALL:
            case T_VARARG: {
                opToken = consumeToken(kind);
                LasmRegisterOperand first = parseRegister();
                if (peekTokenKind() != T_RANGE) {
                    choicePointGenerations[28] = generation;
                }
                // The range is consumed unconditionally (kept from the reconstruction to preserve behavior).
                consumeToken(T_RANGE);
                LasmRegisterOperand last = parseRegister();
                LasmBase.checkRegisterRange(first, last, 0);
                operandA = first;
                operandB = last;
                break;
            }
            case T_RETURN: {
                opToken = consumeToken(T_RETURN);
                int next = peekTokenKind();
                if (next == T_V_NAME || next == T_V) {
                    LasmRegisterOperand first = parseRegister();
                    if (peekTokenKind() != T_RANGE) {
                        choicePointGenerations[29] = generation;
                    }
                    // Same unconditional range as TAILCALL/VARARG (kept from the reconstruction).
                    consumeToken(T_RANGE);
                    LasmRegisterOperand last = parseRegister();
                    LasmBase.checkRegisterRange(first, last, 0);
                    operandA = first;
                    operandB = last;
                } else {
                    choicePointGenerations[30] = generation;
                }
                break;
            }
            case T_FORLOOP:
            case T_FORPREP:
            case T_TFORLOOP:
                opToken = consumeToken(kind);
                operandA = parseRegister();
                argToken = parseJumpTarget();
                break;
            case T_SETLIST: {
                opToken = consumeToken(T_SETLIST);
                LasmRegisterOperand table = parseRegister();
                LasmRegisterOperand lastValue = null;
                if (peekTokenKind() == T_RANGE) {
                    consumeToken(T_RANGE);
                    lastValue = parseRegister();
                    LasmBase.checkRegisterRange(table, lastValue, 1);
                } else {
                    choicePointGenerations[18] = generation;
                }
                argToken = consumeToken(T_INT);
                operandA = table;
                operandB = lastValue;
                break;
            }
            case T_CLOSURE: {
                opToken = consumeToken(T_CLOSURE);
                operandA = parseRegister();
                int next = peekTokenKind();
                if (next == T_FUNC_REF) {
                    consumeToken(T_FUNC_REF);
                    argToken = consumeToken(T_INT);
                    consumeToken(T_RBRACKET);
                } else if (next == T_NAME) {
                    argToken = consumeToken(T_NAME);
                } else {
                    throw failAt(31);
                }
                break;
            }
            default:
                throw failAt(32);
        }
        parseEndLocals(function, 1);
        choicePointGenerations[33] = generation;
        function.assembleInstruction(opToken, operandA, operandB, operandC, argToken, argToken2);
    }

    /** Parses a register operand ({@code vN} or a named register). */
    public final LasmRegisterOperand parseRegister() throws LasmParseException {
        int kind = peekTokenKind();
        if (kind != T_V_NAME && kind != T_V) {
            throw failAt(7);
        }
        consumeToken(kind);
        return new LasmRegisterOperand(dataF);
    }

    /**
     * Parses an RK operand. Note: as reconstructed, only {@code CONST[...]} goes to the constant
     * parser; every other accepted kind (including literals) is parsed as a register.
     */
    public final LuaValue parseRkOperand() throws LasmParseException {
        int kind = peekTokenKind();
        if (kind == T_CONST) {
            return parseConstant();
        }
        switch (kind) {
            case T_V:
            case T_FLOAT:
            case T_NIL:
            case T_TRUE:
            case T_FALSE:
            case T_V_NAME:
            case T_INT:
            case T_HEX:
            case T_STRING:
                return parseRegister();
            default:
                throw failAt(4);
        }
    }

    /** Parses the source of an upvalue: a register or an enclosing upvalue. */
    public final LasmOperand parseUpvalueSource() throws LasmParseException {
        int kind = peekTokenKind();
        if (kind == T_V_NAME || kind == T_V) {
            return parseRegister();
        }
        if (kind == T_U) {
            return parseUpvalue();
        }
        throw failAt(6);
    }

    /** Parses an upvalue operand ({@code uN}). */
    public final LasmUpvalueOperand parseUpvalue() throws LasmParseException {
        consumeToken(T_U);
        return new LasmUpvalueOperand(dataF);
    }

    /** Parses an {@code .upval source name} declaration. */
    public final void parseUpvalueDeclaration(LasmFunction function) throws LasmParseException {
        consumeToken(T_UPVAL);
        LasmOperand source = parseUpvalueSource();
        int kind = peekTokenKind();
        if (kind != T_NIL && kind != T_STRING) {
            throw failAt(9);
        }
        LasmToken nameToken = consumeToken(kind);
        consumeToken(T_EOL);
        function.addUpvalue(source, nameToken);
    }

    /** Parses a whole LASM chunk (optional leading EOL, main function, EOF). */
    public final LuaStringHelper4 parseChunk() throws LasmParseException {
        if (peekTokenKind() == T_EOL) {
            consumeToken(T_EOL);
        } else {
            choicePointGenerations[0] = generation;
        }
        LasmFunction function = parseFunction();
        consumeToken(T_EOF);
        return function;
    }

    /** Builds the parse error listing the token kinds expected at the current position. */
    public LasmParseException generateParseException() {
        expectedSequences.clear();
        boolean[] expectedKinds = new boolean[TOKEN_KIND_COUNT];
        if (failedExpectedKind >= 0) {
            expectedKinds[failedExpectedKind] = true;
            failedExpectedKind = -1;
        }
        for (int point = 0; point < CHOICE_POINT_COUNT; point++) {
            if (choicePointGenerations[point] != generation) {
                continue;
            }
            for (int bit = 0; bit < 32; bit++) {
                int mask = 1 << bit;
                if ((expectedKindMask0[point] & mask) != 0) {
                    expectedKinds[bit] = true;
                }
                if ((expectedKindMask32[point] & mask) != 0) {
                    expectedKinds[bit + 32] = true;
                }
                if ((expectedKindMask64[point] & mask) != 0) {
                    expectedKinds[bit + 64] = true;
                }
            }
        }
        for (int kind = 0; kind < TOKEN_KIND_COUNT; kind++) {
            if (expectedKinds[kind]) {
                expectedSequences.add(new int[]{kind});
            }
        }
        int[][] sequences = new int[expectedSequences.size()][];
        for (int i = 0; i < expectedSequences.size(); i++) {
            sequences[i] = (int[]) expectedSequences.get(i);
        }
        return new LasmParseException(dataF, sequences, LasmTokenImages.TOKEN_IMAGE);
    }

    /** LASM upvalue operand (written like u3). */
    static class LasmUpvalueOperand extends LasmOperand {
        LasmUpvalueOperand(LasmToken token) {
            super(token, LasmBase.parseIntFrom(token, 1));
        }
    }

}
