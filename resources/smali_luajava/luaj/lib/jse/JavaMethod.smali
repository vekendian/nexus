.class Lluaj/lib/jse/JavaMethod;
.super Lluaj/lib/jse/JavaMember;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lluaj/lib/jse/JavaMethod$Overload;
    }
.end annotation


# static fields
.field static final methods:Ljava/util/Map;


# instance fields
.field final method:Ljava/lang/reflect/Method;

.field public uservalue:Lluaj/LuaValue;

.field private final returnType:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-static {v0}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, Lluaj/lib/jse/JavaMethod;->methods:Ljava/util/Map;

    return-void
.end method

.method private constructor <init>(Ljava/lang/reflect/Method;)V
    .locals 2

    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getModifiers()I

    move-result v1

    invoke-direct {p0, v0, v1}, Lluaj/lib/jse/JavaMember;-><init>([Ljava/lang/Class;I)V

    iput-object p1, p0, Lluaj/lib/jse/JavaMethod;->method:Ljava/lang/reflect/Method;

    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v0

    iput-object v0, p0, Lluaj/lib/jse/JavaMethod;->returnType:Ljava/lang/Class;

    :try_start_0
    invoke-virtual {p1}, Ljava/lang/reflect/Method;->isAccessible()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Ljava/lang/reflect/Method;->setAccessible(Z)V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_0
    goto :goto_0

    :catch_0
    move-exception v0

    :goto_0
    return-void
.end method

.method static forMethod(Ljava/lang/reflect/Method;)Lluaj/lib/jse/JavaMethod;
    .locals 3

    sget-object v0, Lluaj/lib/jse/JavaMethod;->methods:Ljava/util/Map;

    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lluaj/lib/jse/JavaMethod;

    if-nez v1, :cond_0

    new-instance v2, Lluaj/lib/jse/JavaMethod;

    invoke-direct {v2, p0}, Lluaj/lib/jse/JavaMethod;-><init>(Ljava/lang/reflect/Method;)V

    move-object v1, v2

    invoke-interface {v0, p0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-object v1
.end method

.method static forMethods([Lluaj/lib/jse/JavaMethod;)Lluaj/LuaFunction;
    .locals 1

    new-instance v0, Lluaj/lib/jse/JavaMethod$Overload;

    invoke-direct {v0, p0}, Lluaj/lib/jse/JavaMethod$Overload;-><init>([Lluaj/lib/jse/JavaMethod;)V

    return-object v0
.end method


# virtual methods
.method public call(Lluaj/LuaValue;)Lluaj/LuaValue;
    .locals 2

    iget-object v0, p0, Lluaj/lib/jse/JavaMethod;->uservalue:Lluaj/LuaValue;

    if-eq p1, v0, :cond_drop

    invoke-static {v0}, Lluaj/Hlp;->touserdata(Lluaj/LuaValue;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v0, p1}, Lluaj/lib/jse/JavaMethod;->invokeMethod(Ljava/lang/Object;Lluaj/Varargs;)Lluaj/LuaValue;

    move-result-object v0

    return-object v0

    :cond_drop
    invoke-static {v0}, Lluaj/Hlp;->touserdata(Lluaj/LuaValue;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lluaj/LuaValue;->f:Lluaj/LuaValue;

    invoke-virtual {p0, v0, v1}, Lluaj/lib/jse/JavaMethod;->invokeMethod(Ljava/lang/Object;Lluaj/Varargs;)Lluaj/LuaValue;

    move-result-object v0

    return-object v0
.end method

.method public call(Lluaj/LuaValue;Lluaj/LuaValue;)Lluaj/LuaValue;
    .locals 2

    iget-object v0, p0, Lluaj/lib/jse/JavaMethod;->uservalue:Lluaj/LuaValue;

    if-eq p1, v0, :cond_drop

    invoke-static {p1, p2}, Lluaj/LuaValue;->N2(Lluaj/LuaValue;Lluaj/Varargs;)Lluaj/Varargs;

    move-result-object v1

    goto :cond_invoke

    :cond_drop
    move-object v1, p2

    :cond_invoke
    invoke-static {v0}, Lluaj/Hlp;->touserdata(Lluaj/LuaValue;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v0, v1}, Lluaj/lib/jse/JavaMethod;->invokeMethod(Ljava/lang/Object;Lluaj/Varargs;)Lluaj/LuaValue;

    move-result-object v0

    return-object v0
.end method

.method public call(Lluaj/LuaValue;Lluaj/LuaValue;Lluaj/LuaValue;)Lluaj/LuaValue;
    .locals 2

    iget-object v0, p0, Lluaj/lib/jse/JavaMethod;->uservalue:Lluaj/LuaValue;

    if-eq p1, v0, :cond_drop

    invoke-static {p1, p2, p3}, Lluaj/LuaValue;->M2(Lluaj/LuaValue;Lluaj/LuaValue;Lluaj/Varargs;)Lluaj/Varargs;

    move-result-object v1

    goto :cond_invoke

    :cond_drop
    invoke-static {p2, p3}, Lluaj/LuaValue;->N2(Lluaj/LuaValue;Lluaj/Varargs;)Lluaj/Varargs;

    move-result-object v1

    :cond_invoke
    invoke-static {v0}, Lluaj/Hlp;->touserdata(Lluaj/LuaValue;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v0, v1}, Lluaj/lib/jse/JavaMethod;->invokeMethod(Ljava/lang/Object;Lluaj/Varargs;)Lluaj/LuaValue;

    move-result-object v0

    return-object v0
.end method

.method public a([Lluaj/LuaValue;)Lluaj/Varargs;
    .locals 1

    invoke-static {p1}, Lluaj/LuaValue;->O2([Lluaj/LuaValue;)Lluaj/Varargs;

    move-result-object v0

    invoke-virtual {p0, v0}, Lluaj/lib/jse/JavaMethod;->invoke(Lluaj/Varargs;)Lluaj/Varargs;

    move-result-object v0

    return-object v0
.end method

.method public invoke(Lluaj/Varargs;)Lluaj/Varargs;
    .locals 3

    iget-object v0, p0, Lluaj/lib/jse/JavaMethod;->uservalue:Lluaj/LuaValue;

    invoke-virtual {p1}, Lluaj/Varargs;->U()I

    move-result v1

    if-lez v1, :cond_keep

    const/4 v2, 0x1

    invoke-virtual {p1, v2}, Lluaj/Varargs;->v(I)Lluaj/LuaValue;

    move-result-object v1

    if-ne v1, v0, :cond_keep

    const/4 v2, 0x2

    invoke-virtual {p1, v2}, Lluaj/Varargs;->e0(I)Lluaj/Varargs;

    move-result-object p1

    :cond_keep
    invoke-static {v0}, Lluaj/Hlp;->touserdata(Lluaj/LuaValue;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v0, p1}, Lluaj/lib/jse/JavaMethod;->invokeMethod(Ljava/lang/Object;Lluaj/Varargs;)Lluaj/LuaValue;

    move-result-object v0

    return-object v0
.end method

.method invokeMethod(Ljava/lang/Object;Lluaj/Varargs;)Lluaj/LuaValue;
    .locals 7

    invoke-virtual {p0, p2}, Lluaj/lib/jse/JavaMethod;->convertArgs(Lluaj/Varargs;)[Ljava/lang/Object;

    move-result-object v0

    # Track Java-side GUI created through luajava: record every
    # addView(receiver, view) with its owner so Nexus can removeView() it
    # when the owning script or module thread ends (the Lua VM tears down
    # but WindowManager/ViewGroup keep showing the view). The owner (see
    # JavaGuiCleanup.currentOwner) is the calling thread, except on the
    # main thread -- luajava callbacks run there -- where it is the current
    # script, because that is the script the callback belongs to. List
    # mutation is locked on
    # Script.class, the same monitor JavaGuiCleanup partitions under, and
    # the whole block is failure-proof: tracking must never break the
    # script's own addView call.
    iget-object v3, p0, Lluaj/lib/jse/JavaMethod;->method:Ljava/lang/reflect/Method;

    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v3

    const-string v4, "addView"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :nexus_jm_skip_track

    if-eqz v0, :nexus_jm_skip_track

    const-class v3, Landroid/ext/Script;

    monitor-enter v3

    :nexus_jm_try
    sget-object v6, Landroid/ext/Script;->s2:Ljava/util/ArrayList;

    if-nez v6, :nexus_jm_track_list

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    sput-object v6, Landroid/ext/Script;->s2:Ljava/util/ArrayList;

    :nexus_jm_track_list
    const/4 v5, 0x0

    aget-object v4, v0, v5                  # arg0 = the view being added

    # Owner resolution lives in the host: MainService.b is package-private
    # to android.ext, which this class cannot read directly.
    invoke-static {}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->currentOwner()Ljava/lang/Object;

    move-result-object v1
    const/4 v5, 0x3

    new-array v5, v5, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object p1, v5, v2                  # [0] = receiver (wm / parent)

    const/4 v2, 0x1

    aput-object v4, v5, v2                  # [1] = view

    const/4 v2, 0x2

    aput-object v1, v5, v2                  # [2] = owner (thread or Script)

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    monitor-exit v3

    goto :nexus_jm_skip_track

    :nexus_jm_try_end
    .catch Ljava/lang/Throwable; {:nexus_jm_try .. :nexus_jm_try_end} :nexus_jm_track_failed

    :nexus_jm_track_failed
    monitor-exit v3

    :nexus_jm_skip_track

    :try_start_0
    iget-object v1, p0, Lluaj/lib/jse/JavaMethod;->returnType:Ljava/lang/Class;

    sget-object v2, Ljava/lang/Void;->TYPE:Ljava/lang/Class;

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Lluaj/lib/jse/JavaMethod;->method:Ljava/lang/reflect/Method;

    invoke-virtual {v1, p1, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lluaj/lib/jse/JavaMethod;->uservalue:Lluaj/LuaValue;

    return-object v1

    :cond_0
    iget-object v1, p0, Lluaj/lib/jse/JavaMethod;->method:Ljava/lang/reflect/Method;

    invoke-virtual {v1, p1, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lluaj/lib/jse/CoerceJavaToLua;->coerce(Ljava/lang/Object;)Lluaj/LuaValue;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v1

    :catch_0
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/Exception;->printStackTrace()V

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "coercion error "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lluaj/LuaValue;->R0(Ljava/lang/String;)Lluaj/LuaValue;

    move-result-object v2

    return-object v2

    :catch_1
    move-exception v1

    new-instance v2, Lluaj/d;

    invoke-virtual {v1}, Ljava/lang/reflect/InvocationTargetException;->getTargetException()Ljava/lang/Throwable;

    move-result-object v3

    invoke-direct {v2, v3}, Lluaj/d;-><init>(Ljava/lang/Throwable;)V

    throw v2
.end method

.method public call()Lluaj/LuaValue;
    .locals 2

    iget-object v0, p0, Lluaj/lib/jse/JavaMethod;->uservalue:Lluaj/LuaValue;

    invoke-static {v0}, Lluaj/Hlp;->touserdata(Lluaj/LuaValue;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lluaj/LuaValue;->f:Lluaj/LuaValue;

    invoke-virtual {p0, v0, v1}, Lluaj/lib/jse/JavaMethod;->invokeMethod(Ljava/lang/Object;Lluaj/Varargs;)Lluaj/LuaValue;

    move-result-object v0

    return-object v0
.end method
# GG-mod addition: uservalue binder (pivot inherited it from LuaValue)
.method public setuservalue(Lluaj/LuaValue;)V
    .locals 0
    iput-object p1, p0, Lluaj/lib/jse/JavaMethod;->uservalue:Lluaj/LuaValue;
    return-void
.end method
