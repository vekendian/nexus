.class public final Lorg/vekendian/nexus/modules/WatchSpec;
.super Ljava/lang/Object;
.source "WatchSpec.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/vekendian/nexus/modules/WatchSpec$Parsed;
    }
.end annotation


# static fields
.field private static final ADDRESS_HINT:Ljava/lang/String; = " (expected 0xHEX or module+0xHEX)"

.field public static final DEFAULT_MODE:Ljava/lang/String; = "sampled"


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 43
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static badAddress(Ljava/lang/String;)Ljava/lang/IllegalArgumentException;
    .registers 4

    .line 242
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "bad watch address: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " (expected 0xHEX or module+0xHEX)"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public static parse(Ljava/lang/String;)Lorg/vekendian/nexus/modules/WatchSpec$Parsed;
    .registers 19

    const-string v0, ""

    if-nez p0, :cond_6

    move-object v1, v0

    goto :goto_a

    .line 51
    :cond_6
    invoke-virtual/range {p0 .. p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    .line 52
    :goto_a
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    const-string v3, "bad watch spec: "

    if-eqz v2, :cond_169

    const-string v2, "sampled"

    const/16 v4, 0x3b

    .line 58
    invoke-virtual {v1, v4}, Ljava/lang/String;->indexOf(I)I

    move-result v4

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-ltz v4, :cond_bd

    .line 60
    invoke-virtual {v1, v6, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v7

    add-int/2addr v4, v5

    .line 61
    invoke-virtual {v1, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v4

    const-string v8, ";"

    invoke-virtual {v4, v8}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v4

    array-length v8, v4

    const/4 v9, 0x0

    const/4 v10, 0x0

    :goto_34
    if-ge v9, v8, :cond_ba

    aget-object v11, v4, v9

    .line 62
    invoke-virtual {v11}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v11

    .line 63
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v12

    if-nez v12, :cond_43

    goto :goto_a2

    :cond_43
    const-string v12, "bt="

    .line 66
    invoke-virtual {v11, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v12

    const-string v13, "bad watch option: "

    if-eqz v12, :cond_91

    const/4 v10, 0x3

    .line 67
    invoke-virtual {v11, v10}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v10

    const-string v12, "1"

    .line 68
    invoke-virtual {v12, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_8f

    const-string v12, "true"

    invoke-virtual {v12, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_67

    goto :goto_8f

    :cond_67
    const-string v12, "0"

    .line 70
    invoke-virtual {v12, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_8d

    const-string v12, "false"

    invoke-virtual {v12, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_78

    goto :goto_8d

    .line 73
    :cond_78
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_8d
    :goto_8d
    const/4 v10, 0x0

    goto :goto_a2

    :cond_8f
    :goto_8f
    const/4 v10, 0x1

    goto :goto_a2

    :cond_91
    const-string v2, "mode="

    .line 76
    invoke-virtual {v11, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_a5

    const/4 v2, 0x5

    .line 77
    invoke-virtual {v11, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    :goto_a2
    add-int/lit8 v9, v9, 0x1

    goto :goto_34

    .line 79
    :cond_a5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_ba
    move/from16 v16, v10

    goto :goto_c0

    :cond_bd
    move-object v7, v1

    const/16 v16, 0x0

    :goto_c0
    const/16 v4, 0x3a

    .line 84
    invoke-virtual {v7, v4}, Ljava/lang/String;->indexOf(I)I

    move-result v8

    if-lez v8, :cond_154

    .line 88
    invoke-virtual {v7, v6, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    add-int/2addr v8, v5

    .line 89
    invoke-virtual {v7, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v3

    const/4 v7, 0x4

    .line 92
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v8

    if-lez v8, :cond_100

    .line 93
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v8

    sub-int/2addr v8, v5

    invoke-virtual {v1, v8}, Ljava/lang/String;->charAt(I)C

    move-result v8

    const/16 v9, 0x30

    if-lt v8, v9, :cond_100

    const/16 v10, 0x39

    if-gt v8, v10, :cond_100

    add-int/lit8 v7, v8, -0x30

    .line 96
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v8

    sub-int/2addr v8, v5

    invoke-virtual {v1, v6, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    .line 99
    :cond_100
    invoke-static {v1}, Lorg/vekendian/nexus/modules/WatchSpec;->validateType(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    .line 100
    invoke-static {v7, v14}, Lorg/vekendian/nexus/modules/WatchSpec;->validateLen(ILjava/lang/String;)I

    move-result v15

    .line 101
    invoke-static {v2}, Lorg/vekendian/nexus/modules/WatchSpec;->validateMode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v17

    const/16 v1, 0x2b

    .line 105
    invoke-virtual {v3, v1}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v2

    const-wide/16 v7, 0x0

    if-lez v2, :cond_146

    .line 107
    invoke-virtual {v3, v6, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    .line 108
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v6

    if-eqz v6, :cond_141

    invoke-virtual {v0, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v1

    if-gez v1, :cond_141

    .line 109
    invoke-virtual {v0, v4}, Ljava/lang/String;->indexOf(I)I

    move-result v1

    if-gez v1, :cond_141

    add-int/2addr v2, v5

    .line 112
    invoke-virtual {v3, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v3, v5}, Lorg/vekendian/nexus/modules/WatchSpec;->parseHexValue(Ljava/lang/String;Ljava/lang/String;Z)J

    move-result-wide v1

    move-object v11, v0

    move-wide v12, v1

    move-wide v9, v7

    goto :goto_14d

    .line 110
    :cond_141
    invoke-static {v3}, Lorg/vekendian/nexus/modules/WatchSpec;->badAddress(Ljava/lang/String;)Ljava/lang/IllegalArgumentException;

    move-result-object v0

    throw v0

    .line 115
    :cond_146
    invoke-static {v3, v3, v6}, Lorg/vekendian/nexus/modules/WatchSpec;->parseHexValue(Ljava/lang/String;Ljava/lang/String;Z)J

    move-result-wide v1

    move-object v11, v0

    move-wide v9, v1

    move-wide v12, v7

    .line 117
    :goto_14d
    new-instance v0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;

    move-object v8, v0

    invoke-direct/range {v8 .. v17}, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;-><init>(JLjava/lang/String;JLjava/lang/String;IZLjava/lang/String;)V

    return-object v0

    .line 86
    :cond_154
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 53
    :cond_169
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static parseFields(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lorg/vekendian/nexus/modules/WatchSpec$Parsed;
    .registers 19

    .line 129
    invoke-static {p3}, Lorg/vekendian/nexus/modules/WatchSpec;->validateType(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    move-object/from16 v0, p4

    .line 130
    invoke-static {v0, v6}, Lorg/vekendian/nexus/modules/WatchSpec;->parseLen(Ljava/lang/String;Ljava/lang/String;)I

    move-result v7

    .line 131
    invoke-static/range {p6 .. p6}, Lorg/vekendian/nexus/modules/WatchSpec;->validateMode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v0, ""

    if-nez p1, :cond_14

    move-object v3, v0

    goto :goto_19

    .line 132
    :cond_14
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    move-object v3, v1

    .line 135
    :goto_19
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v1

    const-wide/16 v4, 0x0

    if-nez v1, :cond_37

    if-nez p0, :cond_25

    move-object v1, v0

    goto :goto_29

    .line 136
    :cond_25
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    :goto_29
    if-nez p0, :cond_2c

    goto :goto_30

    .line 137
    :cond_2c
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    :goto_30
    const/4 v2, 0x0

    .line 136
    invoke-static {v1, v0, v2}, Lorg/vekendian/nexus/modules/WatchSpec;->parseHexValue(Ljava/lang/String;Ljava/lang/String;Z)J

    move-result-wide v0

    move-wide v1, v0

    goto :goto_6a

    :cond_37
    const/16 v1, 0x2b

    .line 139
    invoke-virtual {v3, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v1

    if-gez v1, :cond_73

    const/16 v1, 0x3a

    invoke-virtual {v3, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v1

    if-ltz v1, :cond_48

    goto :goto_73

    :cond_48
    if-nez p2, :cond_4c

    move-object v1, v0

    goto :goto_50

    .line 143
    :cond_4c
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    :goto_50
    const/4 v2, 0x1

    .line 144
    invoke-static {v1, v1, v2}, Lorg/vekendian/nexus/modules/WatchSpec;->parseHexValue(Ljava/lang/String;Ljava/lang/String;Z)J

    move-result-wide v10

    if-nez p0, :cond_58

    goto :goto_5c

    .line 145
    :cond_58
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    .line 146
    :goto_5c
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_68

    .line 147
    invoke-static {v0, v0, v2}, Lorg/vekendian/nexus/modules/WatchSpec;->parseHexValue(Ljava/lang/String;Ljava/lang/String;Z)J

    move-result-wide v0

    move-wide v1, v0

    goto :goto_69

    :cond_68
    move-wide v1, v4

    :goto_69
    move-wide v4, v10

    .line 150
    :goto_6a
    new-instance v10, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;

    move-object v0, v10

    move/from16 v8, p5

    invoke-direct/range {v0 .. v9}, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;-><init>(JLjava/lang/String;JLjava/lang/String;IZLjava/lang/String;)V

    return-object v10

    .line 140
    :cond_73
    :goto_73
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "+"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-nez p2, :cond_83

    goto :goto_87

    .line 141
    :cond_83
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    :goto_87
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 140
    invoke-static {v0}, Lorg/vekendian/nexus/modules/WatchSpec;->badAddress(Ljava/lang/String;)Ljava/lang/IllegalArgumentException;

    move-result-object v0

    throw v0
.end method

.method private static parseHexValue(Ljava/lang/String;Ljava/lang/String;Z)J
    .registers 7

    if-nez p0, :cond_5

    const-string p0, ""

    goto :goto_9

    .line 217
    :cond_5
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    .line 218
    :goto_9
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x3

    if-lt v0, v1, :cond_6b

    const-string v0, "0x"

    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_20

    const-string v0, "0X"

    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_6b

    :cond_20
    const/4 v0, 0x2

    .line 221
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    const/4 v0, 0x0

    .line 222
    :goto_26
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    if-ge v0, v1, :cond_50

    .line 223
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    move-result v1

    const/16 v2, 0x30

    if-lt v1, v2, :cond_38

    const/16 v2, 0x39

    if-le v1, v2, :cond_48

    :cond_38
    const/16 v2, 0x61

    if-lt v1, v2, :cond_40

    const/16 v2, 0x66

    if-le v1, v2, :cond_48

    :cond_40
    const/16 v2, 0x41

    if-lt v1, v2, :cond_4b

    const/16 v2, 0x46

    if-gt v1, v2, :cond_4b

    :cond_48
    add-int/lit8 v0, v0, 0x1

    goto :goto_26

    .line 226
    :cond_4b
    invoke-static {p1}, Lorg/vekendian/nexus/modules/WatchSpec;->badAddress(Ljava/lang/String;)Ljava/lang/IllegalArgumentException;

    move-result-object p0

    throw p0

    :cond_50
    const/16 v0, 0x10

    .line 231
    :try_start_52
    invoke-static {p0, v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;I)J

    move-result-wide v0
    :try_end_56
    .catch Ljava/lang/NumberFormatException; {:try_start_52 .. :try_end_56} :catch_66

    const-wide/16 v2, 0x0

    cmp-long p0, v0, v2

    if-ltz p0, :cond_61

    if-nez p2, :cond_60

    if-eqz p0, :cond_61

    :cond_60
    return-wide v0

    .line 236
    :cond_61
    invoke-static {p1}, Lorg/vekendian/nexus/modules/WatchSpec;->badAddress(Ljava/lang/String;)Ljava/lang/IllegalArgumentException;

    move-result-object p0

    throw p0

    .line 233
    :catch_66
    invoke-static {p1}, Lorg/vekendian/nexus/modules/WatchSpec;->badAddress(Ljava/lang/String;)Ljava/lang/IllegalArgumentException;

    move-result-object p0

    throw p0

    .line 219
    :cond_6b
    invoke-static {p1}, Lorg/vekendian/nexus/modules/WatchSpec;->badAddress(Ljava/lang/String;)Ljava/lang/IllegalArgumentException;

    move-result-object p0

    throw p0
.end method

.method private static parseLen(Ljava/lang/String;Ljava/lang/String;)I
    .registers 4

    if-nez p0, :cond_5

    const-string p0, ""

    goto :goto_9

    .line 172
    :cond_5
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    .line 173
    :goto_9
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const-string v1, "bad watch len: "

    if-eqz v0, :cond_2f

    .line 178
    :try_start_11
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p0
    :try_end_15
    .catch Ljava/lang/NumberFormatException; {:try_start_11 .. :try_end_15} :catch_1a

    .line 182
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/WatchSpec;->validateLen(ILjava/lang/String;)I

    move-result p0

    return p0

    .line 180
    :catch_1a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 174
    :cond_2f
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static validateLen(ILjava/lang/String;)I
    .registers 4

    const/16 v0, 0x8

    const/4 v1, 0x1

    if-eq p0, v1, :cond_25

    const/4 v1, 0x2

    if-eq p0, v1, :cond_25

    const/4 v1, 0x4

    if-eq p0, v1, :cond_25

    if-ne p0, v0, :cond_e

    goto :goto_25

    .line 166
    :cond_e
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "bad watch len: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_25
    :goto_25
    const-string v1, "x"

    .line 168
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2f

    const/16 p0, 0x8

    :cond_2f
    return p0
.end method

.method public static validateMode(Ljava/lang/String;)Ljava/lang/String;
    .registers 4

    const-string v0, "sampled"

    if-nez p0, :cond_5

    return-object v0

    .line 189
    :cond_5
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    .line 190
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_10

    return-object v0

    :cond_10
    const-string v1, "count"

    .line 193
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3e

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3e

    const-string v0, "full"

    .line 194
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_27

    goto :goto_3e

    .line 195
    :cond_27
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "bad watch mode: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3e
    :goto_3e
    return-object p0
.end method

.method public static validateTarget(JLjava/lang/String;J)V
    .registers 8

    if-nez p2, :cond_5

    const-string p2, ""

    goto :goto_9

    .line 202
    :cond_5
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p2

    .line 203
    :goto_9
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    const-wide/16 v1, 0x0

    if-nez v0, :cond_30

    cmp-long p2, p0, v1

    if-lez p2, :cond_16

    return-void

    .line 205
    :cond_16
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "0x"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0, p1}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/WatchSpec;->badAddress(Ljava/lang/String;)Ljava/lang/IllegalArgumentException;

    move-result-object p0

    throw p0

    :cond_30
    const/16 v0, 0x2b

    .line 209
    invoke-virtual {p2, v0}, Ljava/lang/String;->indexOf(I)I

    move-result v0

    if-gez v0, :cond_49

    const/16 v0, 0x3a

    invoke-virtual {p2, v0}, Ljava/lang/String;->indexOf(I)I

    move-result v0

    if-gez v0, :cond_49

    cmp-long v0, p0, v1

    if-ltz v0, :cond_49

    cmp-long p0, p3, v1

    if-ltz p0, :cond_49

    return-void

    .line 211
    :cond_49
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "+0x"

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p3, p4, v1, v2}, Ljava/lang/Math;->max(JJ)J

    move-result-wide p1

    invoke-static {p1, p2}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/WatchSpec;->badAddress(Ljava/lang/String;)Ljava/lang/IllegalArgumentException;

    move-result-object p0

    throw p0
.end method

.method public static validateType(Ljava/lang/String;)Ljava/lang/String;
    .registers 4

    if-nez p0, :cond_5

    const-string p0, ""

    goto :goto_f

    .line 155
    :cond_5
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    :goto_f
    const-string v0, "r"

    .line 156
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_47

    const-string v0, "w"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_47

    const-string v0, "rw"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_47

    const-string v0, "x"

    .line 157
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_30

    goto :goto_47

    .line 158
    :cond_30
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "bad watch type: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_47
    :goto_47
    return-object p0
.end method
