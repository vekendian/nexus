.class public final Lorg/vekendian/nexus/disasm/X86Disasm;
.super Ljava/lang/Object;
.source "X86Disasm.java"


# static fields
.field private static final AVAILABLE:Z


# direct methods
.method static constructor <clinit>()V
    .registers 1

    .line 20
    invoke-static {}, Lorg/vekendian/nexus/disasm/X86Disasm;->load()Z

    move-result v0

    sput-boolean v0, Lorg/vekendian/nexus/disasm/X86Disasm;->AVAILABLE:Z

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static available()Z
    .registers 1

    .line 106
    sget-boolean v0, Lorg/vekendian/nexus/disasm/X86Disasm;->AVAILABLE:Z

    return v0
.end method

.method public static disasm(J[B)Ljava/lang/String;
    .registers 5

    .line 111
    sget-boolean v0, Lorg/vekendian/nexus/disasm/X86Disasm;->AVAILABLE:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_1c

    if-eqz p2, :cond_1c

    array-length v0, p2

    if-nez v0, :cond_b

    goto :goto_1c

    .line 115
    :cond_b
    :try_start_b
    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/disasm/X86Disasm;->nativeDisasm(J[B)Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_1c

    .line 116
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p1

    if-nez p1, :cond_18

    goto :goto_1c

    .line 117
    :cond_18
    invoke-static {p0}, Lorg/vekendian/nexus/disasm/X86Disasm;->toDisplayCase(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1
    :try_end_1c
    .catchall {:try_start_b .. :try_end_1c} :catchall_1c

    :catchall_1c
    :cond_1c
    :goto_1c
    return-object v1
.end method

.method public static disasmHex(JLjava/lang/String;)Ljava/lang/String;
    .registers 3

    .line 164
    invoke-static {p2}, Lorg/vekendian/nexus/disasm/X86Disasm;->parseHex(Ljava/lang/String;)[B

    move-result-object p2

    if-nez p2, :cond_8

    const/4 p0, 0x0

    goto :goto_c

    .line 165
    :cond_8
    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/disasm/X86Disasm;->disasm(J[B)Ljava/lang/String;

    move-result-object p0

    :goto_c
    return-object p0
.end method

.method public static disasmInt(JI)Ljava/lang/String;
    .registers 6

    const/4 v0, 0x4

    new-array v0, v0, [B

    int-to-byte v1, p2

    const/4 v2, 0x0

    aput-byte v1, v0, v2

    ushr-int/lit8 v1, p2, 0x8

    int-to-byte v1, v1

    const/4 v2, 0x1

    aput-byte v1, v0, v2

    ushr-int/lit8 v1, p2, 0x10

    int-to-byte v1, v1

    const/4 v2, 0x2

    aput-byte v1, v0, v2

    ushr-int/lit8 p2, p2, 0x18

    int-to-byte p2, p2

    const/4 v1, 0x3

    aput-byte p2, v0, v1

    .line 159
    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/disasm/X86Disasm;->disasm(J[B)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static disasmLong(JJ)Ljava/lang/String;
    .registers 9

    const/16 v0, 0x8

    new-array v1, v0, [B

    const/4 v2, 0x0

    :goto_5
    if-ge v2, v0, :cond_12

    mul-int/lit8 v3, v2, 0x8

    ushr-long v3, p2, v3

    long-to-int v4, v3

    int-to-byte v3, v4

    .line 149
    aput-byte v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_5

    .line 151
    :cond_12
    invoke-static {p0, p1, v1}, Lorg/vekendian/nexus/disasm/X86Disasm;->disasm(J[B)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static extractFromApk()Z
    .registers 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    const/4 v0, 0x0

    const/4 v1, 0x0

    :try_start_2
    const-string v2, "android.app.ActivityThread"

    .line 58
    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    const-string v3, "currentApplication"

    new-array v4, v1, [Ljava/lang/Class;

    .line 59
    invoke-virtual {v2, v3, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    new-array v3, v1, [Ljava/lang/Object;

    invoke-virtual {v2, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    .line 60
    check-cast v2, Landroid/content/Context;
    :try_end_18
    .catchall {:try_start_2 .. :try_end_18} :catchall_19

    goto :goto_1a

    :catchall_19
    move-object v2, v0

    :goto_1a
    if-nez v2, :cond_1d

    return v1

    .line 66
    :cond_1d
    sget-object v3, Landroid/os/Build;->SUPPORTED_ABIS:[Ljava/lang/String;

    array-length v3, v3

    if-lez v3, :cond_26

    .line 67
    sget-object v0, Landroid/os/Build;->SUPPORTED_ABIS:[Ljava/lang/String;

    aget-object v0, v0, v1

    :cond_26
    if-nez v0, :cond_29

    return v1

    .line 71
    :cond_29
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "lib/"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "/libnexusdis.so"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 72
    new-instance v3, Ljava/util/zip/ZipFile;

    .line 73
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v4

    iget-object v4, v4, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    invoke-direct {v3, v4}, Ljava/util/zip/ZipFile;-><init>(Ljava/lang/String;)V

    .line 75
    :try_start_4a
    invoke-virtual {v3, v0}, Ljava/util/zip/ZipFile;->getEntry(Ljava/lang/String;)Ljava/util/zip/ZipEntry;

    move-result-object v0
    :try_end_4e
    .catchall {:try_start_4a .. :try_end_4e} :catchall_b7

    if-nez v0, :cond_54

    .line 101
    invoke-virtual {v3}, Ljava/util/zip/ZipFile;->close()V

    return v1

    .line 79
    :cond_54
    :try_start_54
    new-instance v4, Ljava/io/File;

    invoke-virtual {v2}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v2

    const-string v5, "native"

    invoke-direct {v4, v2, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 80
    invoke-virtual {v4}, Ljava/io/File;->mkdirs()Z

    .line 81
    new-instance v2, Ljava/io/File;

    const-string v5, "libnexusdis.so"

    invoke-direct {v2, v4, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 82
    invoke-virtual {v2}, Ljava/io/File;->isFile()Z

    move-result v4

    const/4 v5, 0x1

    if-eqz v4, :cond_87

    invoke-virtual {v2}, Ljava/io/File;->length()J

    move-result-wide v6

    invoke-virtual {v0}, Ljava/util/zip/ZipEntry;->getSize()J

    move-result-wide v8

    cmp-long v4, v6, v8

    if-nez v4, :cond_87

    .line 83
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/System;->load(Ljava/lang/String;)V
    :try_end_83
    .catchall {:try_start_54 .. :try_end_83} :catchall_b7

    .line 101
    invoke-virtual {v3}, Ljava/util/zip/ZipFile;->close()V

    return v5

    .line 86
    :cond_87
    :try_start_87
    invoke-virtual {v3, v0}, Ljava/util/zip/ZipFile;->getInputStream(Ljava/util/zip/ZipEntry;)Ljava/io/InputStream;

    move-result-object v0

    .line 87
    new-instance v4, Ljava/io/FileOutputStream;

    invoke-direct {v4, v2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_90
    .catchall {:try_start_87 .. :try_end_90} :catchall_b7

    const/high16 v6, 0x10000

    :try_start_92
    new-array v6, v6, [B

    .line 91
    :goto_94
    invoke-virtual {v0, v6}, Ljava/io/InputStream;->read([B)I

    move-result v7

    if-lez v7, :cond_9e

    .line 92
    invoke-virtual {v4, v6, v1, v7}, Ljava/io/FileOutputStream;->write([BII)V
    :try_end_9d
    .catchall {:try_start_92 .. :try_end_9d} :catchall_af

    goto :goto_94

    .line 95
    :cond_9e
    :try_start_9e
    invoke-virtual {v4}, Ljava/io/FileOutputStream;->close()V

    .line 96
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 98
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/System;->load(Ljava/lang/String;)V
    :try_end_ab
    .catchall {:try_start_9e .. :try_end_ab} :catchall_b7

    .line 101
    invoke-virtual {v3}, Ljava/util/zip/ZipFile;->close()V

    return v5

    :catchall_af
    move-exception v1

    .line 95
    :try_start_b0
    invoke-virtual {v4}, Ljava/io/FileOutputStream;->close()V

    .line 96
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 97
    throw v1
    :try_end_b7
    .catchall {:try_start_b0 .. :try_end_b7} :catchall_b7

    :catchall_b7
    move-exception v0

    .line 101
    invoke-virtual {v3}, Ljava/util/zip/ZipFile;->close()V

    .line 102
    throw v0
.end method

.method private static load()Z
    .registers 3

    const/4 v0, 0x1

    :try_start_1
    const-string v1, "nexusdis"

    .line 27
    invoke-static {v1}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V
    :try_end_6
    .catchall {:try_start_1 .. :try_end_6} :catchall_7

    return v0

    .line 37
    :catchall_7
    :try_start_7
    invoke-static {}, Lorg/vekendian/nexus/disasm/X86Disasm;->extractFromApk()Z

    move-result v1
    :try_end_b
    .catchall {:try_start_7 .. :try_end_b} :catchall_e

    if-eqz v1, :cond_e

    return v0

    :catchall_e
    :cond_e
    :try_start_e
    const-string v1, "nexus.disasm.lib"

    .line 45
    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_20

    .line 46
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_20

    .line 47
    invoke-static {v1}, Ljava/lang/System;->load(Ljava/lang/String;)V
    :try_end_1f
    .catchall {:try_start_e .. :try_end_1f} :catchall_20

    return v0

    :catchall_20
    :cond_20
    const/4 v0, 0x0

    return v0
.end method

.method private static native nativeDisasm(J[B)Ljava/lang/String;
.end method

.method static parseHex(Ljava/lang/String;)[B
    .registers 8

    const/4 v0, 0x0

    if-nez p0, :cond_4

    return-object v0

    .line 172
    :cond_4
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    .line 173
    :goto_f
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v4

    if-ge v3, v4, :cond_2b

    .line 174
    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v4

    const/16 v5, 0x20

    if-eq v4, v5, :cond_28

    const/16 v5, 0x9

    if-eq v4, v5, :cond_28

    const/16 v5, 0xa

    if-eq v4, v5, :cond_28

    .line 176
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_28
    add-int/lit8 v3, v3, 0x1

    goto :goto_f

    .line 179
    :cond_2b
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 180
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    if-eqz v1, :cond_76

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    and-int/lit8 v1, v1, 0x1

    if-nez v1, :cond_76

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    const/16 v3, 0x1e

    if-le v1, v3, :cond_46

    goto :goto_76

    .line 183
    :cond_46
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    div-int/lit8 v1, v1, 0x2

    new-array v3, v1, [B

    :goto_4e
    if-ge v2, v1, :cond_75

    mul-int/lit8 v4, v2, 0x2

    .line 185
    invoke-virtual {p0, v4}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const/16 v6, 0x10

    invoke-static {v5, v6}, Ljava/lang/Character;->digit(CI)I

    move-result v5

    add-int/lit8 v4, v4, 0x1

    .line 186
    invoke-virtual {p0, v4}, Ljava/lang/String;->charAt(I)C

    move-result v4

    invoke-static {v4, v6}, Ljava/lang/Character;->digit(CI)I

    move-result v4

    if-ltz v5, :cond_74

    if-gez v4, :cond_6b

    goto :goto_74

    :cond_6b
    shl-int/lit8 v5, v5, 0x4

    or-int/2addr v4, v5

    int-to-byte v4, v4

    .line 190
    aput-byte v4, v3, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_4e

    :cond_74
    :goto_74
    return-object v0

    :cond_75
    return-object v3

    :cond_76
    :goto_76
    return-object v0
.end method

.method static toDisplayCase(Ljava/lang/String;)Ljava/lang/String;
    .registers 6

    .line 129
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const/4 v1, 0x0

    .line 130
    :goto_a
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v2

    if-ge v1, v2, :cond_32

    .line 131
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v3, 0x78

    if-ne v2, v3, :cond_28

    if-lez v1, :cond_28

    add-int/lit8 v3, v1, -0x1

    .line 132
    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v3

    const/16 v4, 0x30

    if-ne v3, v4, :cond_28

    .line 133
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_2f

    .line 135
    :cond_28
    invoke-static {v2}, Ljava/lang/Character;->toUpperCase(C)C

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :goto_2f
    add-int/lit8 v1, v1, 0x1

    goto :goto_a

    .line 138
    :cond_32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
