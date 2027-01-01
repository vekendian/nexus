.class public final Lorg/vekendian/nexus/link/LinkStore;
.super Ljava/lang/Object;
.source "LinkStore.java"


# static fields
.field private static final FILE:Ljava/lang/String; = "nexus_link"

.field private static final K_ENABLED:Ljava/lang/String; = "link:enabled"

.field private static final K_PORT:Ljava/lang/String; = "link:port"

.field private static final K_TLS_PASSWORD:Ljava/lang/String; = "link:tls_password"

.field private static final K_TLS_SAN_IP:Ljava/lang/String; = "link:tls_san_ip"

.field private static final K_TOKEN:Ljava/lang/String; = "link:token"

.field private static final K_WIRELESS:Ljava/lang/String; = "link:wireless"

.field private static final LEGACY_FILE:Ljava/lang/String; = "nexus_perms"

.field private static final MIGRATED:Ljava/lang/String; = "link:migrated"


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 40
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static clearPort(Landroid/content/Context;)V
    .registers 2

    .line 106
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->migrate(Landroid/content/Context;)V

    .line 107
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string v0, "link:port"

    invoke-interface {p0, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method public static enabled(Landroid/content/Context;)Z
    .registers 3

    .line 86
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->migrate(Landroid/content/Context;)V

    .line 87
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    const-string v0, "link:enabled"

    const/4 v1, 0x0

    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p0

    return p0
.end method

.method private static migrate(Landroid/content/Context;)V
    .registers 7

    .line 55
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "link:migrated"

    const/4 v2, 0x0

    .line 56
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v3

    if-eqz v3, :cond_e

    return-void

    .line 61
    :cond_e
    :try_start_e
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    const-string v3, "nexus_perms"

    .line 62
    invoke-virtual {p0, v3, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0
    :try_end_18
    .catchall {:try_start_e .. :try_end_18} :catchall_81

    .line 66
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    const-string v4, "link:enabled"

    .line 67
    invoke-interface {v0, v4}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_31

    invoke-interface {p0, v4}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_31

    .line 68
    invoke-interface {p0, v4, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v5

    invoke-interface {v3, v4, v5}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    :cond_31
    const-string v4, "link:port"

    .line 70
    invoke-interface {v0, v4}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_46

    invoke-interface {p0, v4}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_46

    .line 71
    invoke-interface {p0, v4, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v5

    invoke-interface {v3, v4, v5}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    :cond_46
    const-string v4, "link:wireless"

    .line 73
    invoke-interface {v0, v4}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_5b

    invoke-interface {p0, v4}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_5b

    .line 74
    invoke-interface {p0, v4, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v2

    invoke-interface {v3, v4, v2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    :cond_5b
    const-string v2, "link:token"

    .line 76
    invoke-interface {v0, v2}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_79

    invoke-interface {p0, v2}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_79

    const/4 v0, 0x0

    .line 77
    invoke-interface {p0, v2, v0}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_79

    .line 78
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_79

    .line 79
    invoke-interface {v3, v2, p0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    :cond_79
    const/4 p0, 0x1

    .line 82
    invoke-interface {v3, v1, p0}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    :catchall_81
    return-void
.end method

.method public static port(Landroid/content/Context;)I
    .registers 3

    .line 96
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->migrate(Landroid/content/Context;)V

    .line 97
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    const-string v0, "link:port"

    const/4 v1, 0x0

    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p0

    return p0
.end method

.method private static prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;
    .registers 3

    .line 44
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    const-string v0, "nexus_link"

    const/4 v1, 0x0

    .line 45
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    return-object p0
.end method

.method static random()Ljava/lang/String;
    .registers 6

    const/16 v0, 0x10

    new-array v1, v0, [B

    .line 186
    new-instance v2, Ljava/security/SecureRandom;

    invoke-direct {v2}, Ljava/security/SecureRandom;-><init>()V

    invoke-virtual {v2, v1}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 187
    new-instance v2, Ljava/lang/StringBuilder;

    const/16 v3, 0x20

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    const/4 v3, 0x0

    :goto_14
    if-ge v3, v0, :cond_2f

    .line 188
    aget-byte v4, v1, v3

    shr-int/lit8 v5, v4, 0x4

    and-int/lit8 v5, v5, 0xf

    .line 189
    invoke-static {v5, v0}, Ljava/lang/Character;->forDigit(II)C

    move-result v5

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    and-int/lit8 v4, v4, 0xf

    .line 190
    invoke-static {v4, v0}, Ljava/lang/Character;->forDigit(II)C

    move-result v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 v3, v3, 0x1

    goto :goto_14

    .line 192
    :cond_2f
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static rotate(Landroid/content/Context;)Ljava/lang/String;
    .registers 3

    .line 178
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->migrate(Landroid/content/Context;)V

    .line 179
    invoke-static {}, Lorg/vekendian/nexus/link/LinkStore;->random()Ljava/lang/String;

    move-result-object v0

    .line 180
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string v1, "link:token"

    invoke-interface {p0, v1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-object v0
.end method

.method public static setEnabled(Landroid/content/Context;Z)V
    .registers 3

    .line 91
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->migrate(Landroid/content/Context;)V

    .line 92
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string v0, "link:enabled"

    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method public static setPort(Landroid/content/Context;I)V
    .registers 3

    .line 101
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->migrate(Landroid/content/Context;)V

    .line 102
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string v0, "link:port"

    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method public static setTlsSanIp(Landroid/content/Context;Ljava/lang/String;)V
    .registers 3

    .line 172
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->migrate(Landroid/content/Context;)V

    .line 173
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    if-nez p1, :cond_f

    const-string p1, ""

    :cond_f
    const-string v0, "link:tls_san_ip"

    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method public static setWireless(Landroid/content/Context;Z)V
    .registers 3

    .line 142
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->migrate(Landroid/content/Context;)V

    .line 143
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    const-string v0, "link:wireless"

    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method public static tlsPassword(Landroid/content/Context;)Ljava/lang/String;
    .registers 4

    .line 153
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->migrate(Landroid/content/Context;)V

    .line 154
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    const-string v0, "link:tls_password"

    const/4 v1, 0x0

    .line 155
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_17

    .line 156
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_17

    return-object v1

    .line 159
    :cond_17
    invoke-static {}, Lorg/vekendian/nexus/link/LinkStore;->random()Ljava/lang/String;

    move-result-object v1

    .line 160
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-object v1
.end method

.method public static tlsSanIp(Landroid/content/Context;)Ljava/lang/String;
    .registers 3

    .line 166
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->migrate(Landroid/content/Context;)V

    .line 167
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    const-string v0, "link:tls_san_ip"

    const/4 v1, 0x0

    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_12

    const-string p0, ""

    :cond_12
    return-object p0
.end method

.method public static token(Landroid/content/Context;)Ljava/lang/String;
    .registers 4

    .line 120
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->migrate(Landroid/content/Context;)V

    .line 121
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    const-string v0, "link:token"

    const/4 v1, 0x0

    .line 122
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_17

    .line 123
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_17

    return-object v1

    .line 126
    :cond_17
    invoke-static {}, Lorg/vekendian/nexus/link/LinkStore;->random()Ljava/lang/String;

    move-result-object v1

    .line 127
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-object v1
.end method

.method public static wireless(Landroid/content/Context;)Z
    .registers 3

    .line 137
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->migrate(Landroid/content/Context;)V

    .line 138
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    const-string v0, "link:wireless"

    const/4 v1, 0x0

    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p0

    return p0
.end method
