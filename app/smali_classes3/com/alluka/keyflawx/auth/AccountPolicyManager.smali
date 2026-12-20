.class public final Lcom/alluka/keyflawx/auth/AccountPolicyManager;
.super Ljava/lang/Object;
.source "AccountPolicyManager.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static checkFeatureOrNotify(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public static getProfileMemberSummary()Ljava/lang/String;
    .locals 1

    const-string v0, ""

    return-object v0
.end method

.method public static getProfileTelegramSummary()Ljava/lang/String;
    .locals 1

    const-string v0, ""

    return-object v0
.end method

.method public static isFeatureAllowed(Ljava/lang/String;)Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public static isProUnlocked()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
