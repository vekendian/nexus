.class public final Lorg/vekendian/nexus/fleet/FleetProvider;
.super Landroid/content/ContentProvider;
.source "FleetProvider.java"


# static fields
.field private static final COLUMNS:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .registers 4

    const-string v0, "url"

    const-string v1, "token"

    const-string v2, "target"

    const-string v3, "linkOn"

    .line 29
    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lorg/vekendian/nexus/fleet/FleetProvider;->COLUMNS:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .registers 1

    .line 27
    invoke-direct {p0}, Landroid/content/ContentProvider;-><init>()V

    return-void
.end method


# virtual methods
.method public call(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;
    .registers 9

    const-string p2, "info"

    .line 38
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_a

    const/4 p1, 0x0

    return-object p1

    .line 41
    :cond_a
    new-instance p1, Landroid/os/Bundle;

    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 42
    invoke-virtual {p0}, Lorg/vekendian/nexus/fleet/FleetProvider;->getContext()Landroid/content/Context;

    move-result-object p2

    const/4 p3, 0x0

    const-string v0, ""

    if-eqz p2, :cond_2e

    .line 47
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result p3

    .line 48
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->port()I

    move-result v1

    if-nez v1, :cond_26

    .line 50
    invoke-static {p2}, Lorg/vekendian/nexus/link/LinkHost;->rememberedPort(Landroid/content/Context;)I

    move-result v1

    .line 52
    :cond_26
    invoke-static {p2}, Lorg/vekendian/nexus/link/LinkHost;->token(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p2

    move v4, v1

    move v1, p3

    move p3, v4

    goto :goto_30

    :cond_2e
    move-object p2, v0

    const/4 v1, 0x0

    .line 54
    :goto_30
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "127.0.0.1:"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    const-string v2, "url"

    invoke-virtual {p1, v2, p3}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p3, "token"

    .line 55
    invoke-virtual {p1, p3, p2}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 58
    :try_start_4b
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->targetPackage()Ljava/lang/String;

    move-result-object p2
    :try_end_4f
    .catchall {:try_start_4b .. :try_end_4f} :catchall_53

    if-nez p2, :cond_52

    goto :goto_53

    :cond_52
    move-object v0, p2

    :catchall_53
    :goto_53
    const-string p2, "target"

    .line 62
    invoke-virtual {p1, p2, v0}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p2, "linkOn"

    .line 63
    invoke-virtual {p1, p2, v1}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    return-object p1
.end method

.method public delete(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I
    .registers 4

    const/4 p1, 0x0

    return p1
.end method

.method public getType(Landroid/net/Uri;)Ljava/lang/String;
    .registers 2

    const-string p1, "vnd.android.cursor.item/nexus-fleet"

    return-object p1
.end method

.method public insert(Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri;
    .registers 3

    const/4 p1, 0x0

    return-object p1
.end method

.method public onCreate()Z
    .registers 2

    const/4 v0, 0x1

    return v0
.end method

.method public query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
    .registers 8

    const-string p1, "info"

    const/4 p2, 0x0

    .line 70
    invoke-virtual {p0, p1, p2, p2}, Lorg/vekendian/nexus/fleet/FleetProvider;->call(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object p1

    .line 71
    new-instance p2, Landroid/database/MatrixCursor;

    sget-object p3, Lorg/vekendian/nexus/fleet/FleetProvider;->COLUMNS:[Ljava/lang/String;

    invoke-direct {p2, p3}, Landroid/database/MatrixCursor;-><init>([Ljava/lang/String;)V

    if-eqz p1, :cond_40

    const/4 p3, 0x4

    new-array p3, p3, [Ljava/lang/Object;

    const-string p4, "url"

    const-string p5, ""

    .line 74
    invoke-virtual {p1, p4, p5}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    const/4 v0, 0x0

    aput-object p4, p3, v0

    const/4 p4, 0x1

    const-string v1, "token"

    .line 75
    invoke-virtual {p1, v1, p5}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    aput-object v1, p3, p4

    const/4 p4, 0x2

    const-string v1, "target"

    .line 76
    invoke-virtual {p1, v1, p5}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p5

    aput-object p5, p3, p4

    const/4 p4, 0x3

    const-string p5, "linkOn"

    .line 77
    invoke-virtual {p1, p5, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    aput-object p1, p3, p4

    .line 73
    invoke-virtual {p2, p3}, Landroid/database/MatrixCursor;->addRow([Ljava/lang/Object;)V

    :cond_40
    return-object p2
.end method

.method public update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    .registers 5

    const/4 p1, 0x0

    return p1
.end method
