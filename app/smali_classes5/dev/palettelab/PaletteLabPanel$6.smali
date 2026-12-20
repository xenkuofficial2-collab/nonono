.class Ldev/palettelab/PaletteLabPanel$6;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel;->buildDetect()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/palettelab/PaletteLabPanel;


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteLabPanel;)V
    .registers 2

    .prologue
    .line 335
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$6;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .prologue
    .line 336
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$6;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->scanner:Ljava/lang/Runnable;
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$1000(Ldev/palettelab/PaletteLabPanel;)Ljava/lang/Runnable;

    move-result-object v0

    if-eqz v0, :cond_11

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$6;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->scanner:Ljava/lang/Runnable;
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$1000(Ldev/palettelab/PaletteLabPanel;)Ljava/lang/Runnable;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    :cond_11
    return-void
.end method
