.class Lcom/eureka/keytools/ToolsOverlay$3;
.super Ljava/lang/Object;
.source "ToolsOverlay.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/eureka/keytools/ToolsOverlay;->showOnUiThread(Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$a:Landroid/app/Activity;

.field final synthetic val$dialog:Landroid/app/Dialog;


# direct methods
.method constructor <init>(Landroid/app/Dialog;Landroid/app/Activity;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 114
    iput-object p1, p0, Lcom/eureka/keytools/ToolsOverlay$3;->val$dialog:Landroid/app/Dialog;

    iput-object p2, p0, Lcom/eureka/keytools/ToolsOverlay$3;->val$a:Landroid/app/Activity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .prologue
    .line 115
    iget-object v0, p0, Lcom/eureka/keytools/ToolsOverlay$3;->val$dialog:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    iget-object v0, p0, Lcom/eureka/keytools/ToolsOverlay$3;->val$a:Landroid/app/Activity;

    # invokes: Lcom/eureka/keytools/ToolsOverlay;->openPaletteLab(Landroid/app/Activity;)V
    invoke-static {v0}, Lcom/eureka/keytools/ToolsOverlay;->access$100(Landroid/app/Activity;)V

    return-void
.end method
