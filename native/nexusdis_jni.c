/*
 * JNI bridge: Java_org_vekendian_nexus_disasm_X86Disasm_nativeDisasm
 *
 * Decodes ONE x86-64 instruction (Capstone in 64-bit mode, Intel syntax)
 * from the given bytes at the given address and returns
 * "<mnemonic> <op_str>" (trimmed), or null when the bytes do not decode.
 * Capstone sources are fetched by build-native.sh --disasm (pinned
 * release + sha256); this file is the only Nexus-owned C here.
 */
#include <jni.h>
#include <capstone/capstone.h>
#include <stdlib.h>
#include <string.h>

JNIEXPORT jstring JNICALL
Java_org_vekendian_nexus_disasm_X86Disasm_nativeDisasm(JNIEnv *env,
                                                      jclass clazz,
                                                      jlong address,
                                                      jbyteArray code) {
    (void)clazz;
    if (code == NULL) return NULL;
    jsize len = (*env)->GetArrayLength(env, code);
    if (len <= 0 || len > 15) return NULL;
    unsigned char buf[15];
    (*env)->GetByteArrayRegion(env, code, 0, len, (jbyte *)buf);

    csh handle = 0;
    if (cs_open(CS_ARCH_X86, CS_MODE_64, &handle) != CS_ERR_OK) return NULL;
    cs_option(handle, CS_OPT_DETAIL, CS_OPT_OFF);
    cs_insn *insn = NULL;
    size_t n = cs_disasm(handle, buf, (size_t)len, (uint64_t)address, 1, &insn);
    jstring result = NULL;
    if (n > 0 && insn != NULL) {
        char text[512];
        const char *ops = insn[0].mnemonic;
        /* "<mnemonic> <op_str>" with a single separating space. */
        size_t used = 0;
        size_t mlen = strlen(insn[0].mnemonic);
        if (mlen >= sizeof(text)) mlen = sizeof(text) - 1;
        memcpy(text, insn[0].mnemonic, mlen);
        used = mlen;
        if (insn[0].op_str[0] != '\0' && used + 1 < sizeof(text)) {
            text[used++] = ' ';
            size_t olen = strlen(insn[0].op_str);
            if (olen > sizeof(text) - 1 - used) olen = sizeof(text) - 1 - used;
            memcpy(text + used, insn[0].op_str, olen);
            used += olen;
        }
        text[used] = '\0';
        (void)ops;
        result = (*env)->NewStringUTF(env, text);
    }
    if (insn != NULL) cs_free(insn, n);
    cs_close(&handle);
    return result;
}
