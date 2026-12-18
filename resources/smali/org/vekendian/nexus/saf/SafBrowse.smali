.class public final Lorg/vekendian/nexus/saf/SafBrowse;
.super Ljava/lang/Object;
.source "SafBrowse.java"


# static fields
.field public static final DISMISS:Landroid/content/DialogInterface$OnDismissListener;

.field private static volatile root:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    .line 35
    new-instance v0, Lorg/vekendian/nexus/saf/SafBrowse$1;

    invoke-direct {v0}, Lorg/vekendian/nexus/saf/SafBrowse$1;-><init>()V

    sput-object v0, Lorg/vekendian/nexus/saf/SafBrowse;->DISMISS:Landroid/content/DialogInterface$OnDismissListener;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 42
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static clean(Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    const/4 v0, 0x0

    if-eqz p0, :cond_14

    .line 110
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_a

    goto :goto_14

    .line 114
    :cond_a
    :try_start_a
    new-instance v1, Ljava/io/File;

    invoke-direct {v1, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->getCanonicalPath()Ljava/lang/String;

    move-result-object p0
    :try_end_13
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_13} :catch_14
    .catch Ljava/lang/SecurityException; {:try_start_a .. :try_end_13} :catch_14

    return-object p0

    :catch_14
    :cond_14
    :goto_14
    return-object v0
.end method

.method public static enter(Ljava/lang/String;)V
    .registers 1

    .line 47
    invoke-static {p0}, Lorg/vekendian/nexus/saf/SafBrowse;->clean(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/saf/SafBrowse;->root:Ljava/lang/String;

    return-void
.end method

.method public static leave()V
    .registers 1

    const/4 v0, 0x0

    .line 52
    sput-object v0, Lorg/vekendian/nexus/saf/SafBrowse;->root:Ljava/lang/String;

    return-void
.end method

.method public static under(Ljava/lang/String;)Z
    .registers 2

    .line 88
    sget-object v0, Lorg/vekendian/nexus/saf/SafBrowse;->root:Ljava/lang/String;

    if-eqz v0, :cond_c

    .line 89
    invoke-static {p0, v0}, Lorg/vekendian/nexus/saf/SafBrowse;->under(Ljava/lang/String;Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_c

    const/4 p0, 0x1

    goto :goto_d

    :cond_c
    const/4 p0, 0x0

    :goto_d
    return p0
.end method

.method public static under(Ljava/lang/String;Ljava/lang/String;)Z
    .registers 4

    .line 94
    invoke-static {p0}, Lorg/vekendian/nexus/saf/SafBrowse;->clean(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 95
    invoke-static {p1}, Lorg/vekendian/nexus/saf/SafBrowse;->clean(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p0, :cond_32

    if-nez p1, :cond_d

    goto :goto_32

    .line 99
    :cond_d
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_15

    const/4 p0, 0x1

    return p0

    :cond_15
    const-string v0, "/"

    .line 102
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1e

    goto :goto_2d

    :cond_1e
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :goto_2d
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p0

    return p0

    :cond_32
    :goto_32
    const/4 p0, 0x0

    return p0
.end method

.method public static up(Ljava/io/File;)Ljava/io/File;
    .registers 5

    const-string v0, "/"

    if-nez p0, :cond_a

    .line 66
    new-instance p0, Ljava/io/File;

    invoke-direct {p0, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    return-object p0

    .line 68
    :cond_a
    sget-object v1, Lorg/vekendian/nexus/saf/SafBrowse;->root:Ljava/lang/String;

    .line 69
    invoke-virtual {p0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v2

    if-nez v1, :cond_1a

    if-nez v2, :cond_19

    .line 71
    new-instance v2, Ljava/io/File;

    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    :cond_19
    return-object v2

    .line 73
    :cond_1a
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lorg/vekendian/nexus/saf/SafBrowse;->clean(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_2c

    if-nez v2, :cond_2b

    .line 75
    new-instance v2, Ljava/io/File;

    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    :cond_2b
    return-object v2

    .line 77
    :cond_2c
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_40

    .line 78
    new-instance v0, Ljava/io/File;

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    move-result v0

    if-eqz v0, :cond_3e

    goto :goto_3f

    :cond_3e
    const/4 p0, 0x0

    :goto_3f
    return-object p0

    :cond_40
    if-nez v2, :cond_43

    return-object p0

    .line 83
    :cond_43
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, Lorg/vekendian/nexus/saf/SafBrowse;->under(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_4e

    move-object p0, v2

    :cond_4e
    return-object p0
.end method
