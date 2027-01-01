package org.vekendian.nexus.lua.asm;


import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;

import org.vekendian.nexus.data.GrowingArrays;
import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaStringHelper4;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.SubstringHelper;
import org.vekendian.nexus.lua.compiler.CompilerConstants;
import org.vekendian.nexus.lua.compiler.InstructionPtr;
import org.vekendian.nexus.lua.compiler.LasmFuncState;
import org.vekendian.nexus.lua.runtime.LocalVariableInfo;
import org.vekendian.nexus.lua.runtime.UpvalueDescriptor;
import org.vekendian.nexus.lua.support.LasmToken;
import org.vekendian.nexus.lua.support.LasmTokenException;


/**
 * Function prototype being assembled from LASM source: collects code, constants, locals,
 * upvalues, labels and nested functions, then resolves forward references in {@link #getCopyOf2()}.
 */
public class LasmFunction extends LuaStringHelper4 {
    /** Token kind of an unsigned integer literal (INT). */
    private static final int TOKEN_INT = 79;
    /** Token kind of a signed integer literal (SINT), used as a literal jump offset. */
    private static final int TOKEN_SIGNED_INT = 60;
    /** Placeholder Bx emitted for a closure whose function index is resolved later. */
    private static final int UNRESOLVED_FUNCTION_INDEX = 262143;

    LasmIndexedToken[] lasmBaseHelper2Array;
    LasmFuncState codeEmitter;
    HashMap constantIndexes;
    HashMap labels;
    HashMap functionsByName;
    LasmIndexedToken[] lasmBaseHelper2Array2;
    LasmIndexedToken[] lasmBaseHelper2Array3;
    int constantCount = 0;
    int codeSize = 0;
    int currentLine = 0;
    int functionCount = 0;
    int lineInfoSize = 0;
    int localVarCount = 0;
    int upvalueCount = 0;
    int pendingJumpCount = 0;
    int pendingClosureCount = 0;

    LasmFunction() {
        luaValueArray = new LuaValue[8];
        intArray = new int[8];
        luaStringHelper4Array = new LuaStringHelper4[8];
        intArray2 = new int[8];
        luaStringHelperArray = new LocalVariableInfo[8];
        luaStringHelper2Array = new UpvalueDescriptor[8];
        lasmBaseHelper2Array2 = new LasmIndexedToken[8];
        lasmBaseHelper2Array3 = new LasmIndexedToken[8];
        constantIndexes = new HashMap();
        labels = new HashMap();
        functionsByName = new HashMap();
        codeEmitter = new LasmFuncState(this);
    }

    /** Encodes an operand as an RK value: register index as is, constants with the RK constant flag. */
    int encodeRk(LuaValue operand) {
        return operand instanceof LasmOperand ? operand.getIntValue13() : SubstringHelper.getL(constantIndex(operand));
    }

    void addFunction(LasmToken nameToken, LasmFunction function) {
        String lowerName = nameToken.text.toLowerCase(Locale.ENGLISH);
        LasmIndexedToken existing = (LasmIndexedToken) functionsByName.get(lowerName);
        if (existing != null) {
            throw new LasmTokenException(nameToken, "Duplicate function name '" + nameToken.text + "' (used at line " + existing.fVar13.intValue2 + ")");
        }
        functionsByName.put(lowerName, new LasmIndexedToken(nameToken, functionCount));
        luaStringHelper4Array = (LuaStringHelper4[]) GrowingArrays.append(luaStringHelper4Array, functionCount++, function);
    }

    void defineLabel(LasmToken labelToken) {
        String lowerName = labelToken.text.toLowerCase(Locale.ENGLISH);
        LasmIndexedToken existing = (LasmIndexedToken) labels.get(lowerName);
        if (existing != null) {
            throw new LasmTokenException(labelToken, "Try redefine label '" + labelToken.text + "' (already defined at line " + existing.fVar13.intValue2 + ")");
        }
        labels.put(lowerName, new LasmIndexedToken(labelToken, codeSize));
    }

    void setCurrentLine(LasmToken lineToken) {
        currentLine = LasmBase.parseInt(lineToken);
    }

    /** Appends an encoded instruction (and its source line when one is set). */
    public int emitInstruction(int instruction) {
        if (currentLine != 0) {
            if (intArray2.length <= codeSize) {
                intArray2 = Arrays.copyOf(intArray2, GrowingArrays.growSize(codeSize + 1));
            }
            intArray2[codeSize] = currentLine;
            lineInfoSize = codeSize + 1;
        }
        intArray = GrowingArrays.append(intArray, codeSize++, instruction);
        return 0;
    }

    /** Lua opcode for an instruction token kind (5 = MOVE, 7..42 map to opcode kind-4, 43..49 to the extended opcodes 40..46). */
    private static int luaOpcode(int tokenKind) {
        if (tokenKind == 5) {
            return 0;
        }
        if (tokenKind >= 43) {
            return tokenKind - 3;
        }
        return tokenKind - 4;
    }

    void assembleInstruction(LasmToken opToken, LuaValue operandA, LuaValue operandB, LuaValue operandC, LasmToken argToken, LasmToken argToken2) {
        checkOperand(operandA);
        checkOperand(operandB);
        checkOperand(operandC);
        try {
            int tokenKind = opToken.intValue;
            if (tokenKind == TOKEN_INT) {
                // "OP[n] 0x..." form: raw encoded instruction given as a hex literal.
                emitInstruction(LasmBase.parseHexInt(argToken));
                return;
            }
            switch (tokenKind) {
                // A B
                case 5:
                case 9:
                case 13:
                case 23:
                case 24:
                case 25:
                case 44:
                    codeEmitter.codeABC(luaOpcode(tokenKind), operandA.getIntValue13(), operandB.getIntValue13(), 0);
                    return;
                // A RK(B) RK(C)
                case 10:
                case 11:
                case 12:
                case 14:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 26:
                case 43:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    codeEmitter.codeABC(luaOpcode(tokenKind), operandA.getIntValue13(), encodeRk(operandB), encodeRk(operandC));
                    return;
                case 6: // LOADK
                    codeEmitter.codeK(operandA.getIntValue13(), constantIndex(operandB));
                    return;
                case 7: { // LOADBOOL
                    LasmFuncState emitter = codeEmitter;
                    int target = operandA.getIntValue13();
                    int value = LasmBase.parseInt(argToken);
                    emitter.codeABC(3, target, value, argToken2 == null ? 0 : 1);
                    return;
                }
                case 8: // LOADNIL
                    codeEmitter.codeABC(4, operandA.getIntValue13(), operandB.getIntValue13() - operandA.getIntValue13(), 0);
                    return;
                case 15: // NEWTABLE
                    codeEmitter.codeABC(11, operandA.getIntValue13(), LasmBase.parseInt(argToken), LasmBase.parseInt(argToken2));
                    return;
                case 27: { // JMP
                    LasmFuncState emitter = codeEmitter;
                    int registerArg = 0;
                    if (operandA == null) {
                        // Kept from the reconstruction: dereferences null (NPE is wrapped below).
                        registerArg = operandA.getIntValue13() + 1;
                    }
                    emitter.codeAsBx(23, registerArg, resolveJumpOffset(argToken));
                    return;
                }
                // A sBx (FORLOOP, FORPREP, TFORLOOP)
                case 36:
                case 37:
                case 39: {
                    LasmFuncState emitter = codeEmitter;
                    emitter.codeAsBx(luaOpcode(tokenKind), operandA.getIntValue13(), resolveJumpOffset(argToken));
                    return;
                }
                // EQ, LT, LE: A RK(B) RK(C) with A taken from the number argument
                case 28:
                case 29:
                case 30:
                    codeEmitter.codeABC(luaOpcode(tokenKind), LasmBase.parseInt(argToken), encodeRk(operandA), encodeRk(operandB));
                    return;
                // TEST, TESTSET
                case 31:
                case 32: {
                    LasmFuncState emitter = codeEmitter;
                    int target = operandA.getIntValue13();
                    int source = 0;
                    if (operandB == null) {
                        // Kept from the reconstruction: dereferences null (NPE is wrapped below).
                        source = operandB.getIntValue13();
                    }
                    emitter.codeABC(luaOpcode(tokenKind), target, source, LasmBase.parseInt(argToken));
                    return;
                }
                case 33: { // CALL
                    int argCount = operandB == null ? 0 : (operandB.getIntValue13() - operandA.getIntValue13()) + 1;
                    int resultCount = 1;
                    if (argToken != null) {
                        resultCount = 0;
                    } else if (operandC != null) {
                        resultCount = (operandC.getIntValue13() - operandA.getIntValue13()) + 2;
                    }
                    codeEmitter.codeABC(29, operandA.getIntValue13(), argCount, resultCount);
                    return;
                }
                // TAILCALL, VARARG
                case 34:
                case 42: {
                    LasmFuncState emitter = codeEmitter;
                    int base = operandA.getIntValue13();
                    int count = operandB == null ? 0 : (operandB.getIntValue13() - operandA.getIntValue13()) + 1;
                    emitter.codeABC(luaOpcode(tokenKind), base, count, 0);
                    return;
                }
                case 35: { // RETURN
                    int base = operandA != null ? operandA.getIntValue13() : 0;
                    int count = 1;
                    if (operandA != null) {
                        count = operandB == null ? 0 : (operandB.getIntValue13() - operandA.getIntValue13()) + 2;
                    }
                    codeEmitter.codeABC(31, base, count, 0);
                    return;
                }
                case 38: // TFORCALL
                    codeEmitter.codeABC(34, operandA.getIntValue13(), 0, (operandB.getIntValue13() - operandA.getIntValue13()) - 2);
                    return;
                case 40: // SETLIST
                    if (operandB == null) {
                        operandB = operandA;
                    }
                    codeEmitter.codeSetList(operandA.getIntValue13(), operandB.getIntValue13() - operandA.getIntValue13(), LasmBase.parseInt(argToken));
                    return;
                case 41: // CLOSURE
                    codeEmitter.codeABx(37, operandA.getIntValue13(), resolveFunctionIndex(argToken));
                    return;
                default:
                    throw new LasmTokenException(opToken, "Unknow token for OP: '" + opToken.text + "'");
            }
        } catch (Throwable e) {
            if (e instanceof LasmTokenException) {
                throw e;
            }
            throw new LasmTokenException(opToken, "Failed assemble OP '" + opToken.text + "'", e);
        }
    }

    void addUpvalue(LasmOperand source, LasmToken nameToken) {
        UpvalueDescriptor[] upvalues = luaStringHelper2Array;
        int index = upvalueCount++;
        luaStringHelper2Array = (UpvalueDescriptor[]) GrowingArrays.append(upvalues, index, new UpvalueDescriptor(LasmBase.parseStringLiteral(nameToken), source instanceof LasmRegisterOperand, source.intValue13));
    }

    /** Trims all tables to their used size, patches forward jumps/closures and releases assembly state. */
    LasmFunction finish() throws LasmTokenException {
        if (luaValueArray.length != constantCount) {
            luaValueArray = Arrays.copyOf(luaValueArray, constantCount);
        }
        if (intArray.length != codeSize) {
            intArray = Arrays.copyOf(intArray, codeSize);
        }
        if (luaStringHelper4Array.length != functionCount) {
            luaStringHelper4Array = Arrays.copyOf(luaStringHelper4Array, functionCount);
        }
        if (intArray2.length != lineInfoSize) {
            intArray2 = Arrays.copyOf(intArray2, lineInfoSize);
        }
        if (luaStringHelperArray.length != localVarCount) {
            luaStringHelperArray = Arrays.copyOf(luaStringHelperArray, localVarCount);
        }
        if (luaStringHelper2Array.length != upvalueCount) {
            luaStringHelper2Array = Arrays.copyOf(luaStringHelper2Array, upvalueCount);
        }
        int jumpCount = pendingJumpCount;
        for (int i = 0; i < jumpCount; i++) {
            LasmIndexedToken jump = lasmBaseHelper2Array2[i];
            LasmIndexedToken label = (LasmIndexedToken) labels.get(jump.fVar13.text.toLowerCase(Locale.ENGLISH));
            if (label == null) {
                throw new LasmTokenException(jump.fVar13, "The label " + jump.fVar13.text + " is missing");
            }
            CompilerConstants.setArgSBx(new InstructionPtr(intArray, jump.intValue), (label.intValue - jump.intValue) - 1);
        }
        int closureCount = pendingClosureCount;
        for (int i = 0; i < closureCount; i++) {
            LasmIndexedToken closure = lasmBaseHelper2Array3[i];
            LasmIndexedToken function = (LasmIndexedToken) functionsByName.get(closure.fVar13.text.toLowerCase(Locale.ENGLISH));
            if (function == null) {
                throw new LasmTokenException(closure.fVar13, "The function " + closure.fVar13.text + " is missing");
            }
            CompilerConstants.setArgBx(new InstructionPtr(intArray, closure.intValue), function.intValue);
        }
        int registerCount = lasmBaseHelper2Array.length;
        for (int i = 0; i < registerCount; i++) {
            LasmIndexedToken openLocal = lasmBaseHelper2Array[i];
            if (openLocal != null) {
                throw new LasmTokenException(openLocal.fVar13, "No '.end local' for local variable v" + i);
            }
        }
        lasmBaseHelper2Array2 = null;
        lasmBaseHelper2Array3 = null;
        constantIndexes = null;
        labels = null;
        functionsByName = null;
        codeEmitter = null;
        lasmBaseHelper2Array = null;
        return this;
    }

    void checkOperand(LuaValue luaValue) {
    }

    void endLocal(LasmRegisterOperand register, LasmToken nameToken, int pcOffset) {
        checkOperand(register);
        int registerIndex = register.getIntValue13();
        LasmIndexedToken openLocal = lasmBaseHelper2Array[registerIndex];
        if (openLocal == null) {
            throw new LasmTokenException(register.fVar13, "Try end not defined local variable v" + registerIndex);
        }
        if (!openLocal.fVar13.text.equals(nameToken.text)) {
            throw new LasmTokenException(register.fVar13, "Try end local variable v" + registerIndex + " with different name (v" + registerIndex + " defined at line " + lasmBaseHelper2Array[registerIndex].fVar13.intValue2 + " as '" + lasmBaseHelper2Array[registerIndex].fVar13.text + "')");
        }
        LocalVariableInfo[] localVars = luaStringHelperArray;
        LasmIndexedToken[] openLocals = lasmBaseHelper2Array;
        localVars[openLocals[registerIndex].intValue].intValue2 = codeSize + pcOffset;
        openLocals[registerIndex] = null;
    }

    /** Index of a constant in the constant table, adding it on first use. */
    int constantIndex(LuaValue constant) {
        if (constant instanceof LasmConstOperand) {
            return constant.getIntValue13();
        }
        Integer index = (Integer) constantIndexes.get(constant);
        if (index == null) {
            index = Integer.valueOf(constantCount);
            constantIndexes.put(constant, index);
            LuaValue[] constants = luaValueArray;
            int count = constantCount++;
            luaValueArray = (LuaValue[]) GrowingArrays.append(constants, count, constant);
        }
        return index.intValue();
    }

    /** Jump offset to a label; unknown labels are queued and patched in {@link #getCopyOf2()}. */
    int resolveJumpOffset(LasmToken labelToken) {
        if (labelToken.intValue == TOKEN_SIGNED_INT) {
            return LasmBase.parseInt(labelToken);
        }
        LasmIndexedToken label = (LasmIndexedToken) labels.get(labelToken.text.toLowerCase(Locale.ENGLISH));
        if (label != null) {
            return (label.intValue - codeSize) - 1;
        }
        LasmIndexedToken[] pendingJumps = lasmBaseHelper2Array2;
        int count = pendingJumpCount++;
        lasmBaseHelper2Array2 = (LasmIndexedToken[]) GrowingArrays.append(pendingJumps, count, new LasmIndexedToken(labelToken, codeSize));
        return -1;
    }

    /** Nested function index for a closure; named functions are queued and patched in {@link #getCopyOf2()}. */
    int resolveFunctionIndex(LasmToken functionToken) {
        if (functionToken.intValue == TOKEN_INT) {
            return LasmBase.parseInt(functionToken);
        }
        LasmIndexedToken[] pendingClosures = lasmBaseHelper2Array3;
        int count = pendingClosureCount++;
        lasmBaseHelper2Array3 = (LasmIndexedToken[]) GrowingArrays.append(pendingClosures, count, new LasmIndexedToken(functionToken, codeSize));
        return UNRESOLVED_FUNCTION_INDEX;
    }

    void setMaxStackSize(LasmToken token) {
        int maxStackSize = Math.max(2, LasmBase.parseIntUpTo(token, 255));
        intValue14 = maxStackSize;
        if (maxStackSize < intValue12) {
            throw new LasmTokenException(token, ".maxstacksize (" + intValue14 + ") must be not less .numparams (" + intValue12 + ")");
        }
        lasmBaseHelper2Array = new LasmIndexedToken[maxStackSize];
    }

    void beginLocal(LasmRegisterOperand register, LasmToken nameToken) {
        checkOperand(register);
        int registerIndex = register.getIntValue13();
        LasmIndexedToken[] openLocals = lasmBaseHelper2Array;
        if (openLocals[registerIndex] != null) {
            throw new LasmTokenException(register.fVar13, "Try redefine not ended local variable v" + registerIndex + " (v" + registerIndex + " defined at line " + lasmBaseHelper2Array[registerIndex].fVar13.intValue2 + " as '" + lasmBaseHelper2Array[registerIndex].fVar13.text + "')");
        }
        openLocals[registerIndex] = new LasmIndexedToken(nameToken, localVarCount);
        LocalVariableInfo[] localVars = luaStringHelperArray;
        int index = localVarCount++;
        LuaString name = LasmBase.parseStringLiteral(nameToken);
        int pc = codeSize;
        luaStringHelperArray = (LocalVariableInfo[]) GrowingArrays.append(localVars, index, new LocalVariableInfo(name, pc, pc + 1));
    }

    /** A name token bound to an index (label pc, function slot, local slot or pending fix-up position). */
    static class LasmIndexedToken {

        LasmToken fVar13;

        int intValue;

        LasmIndexedToken(LasmToken token, int index) {
            this.fVar13 = token;
            this.intValue = index;
        }
    }

}
