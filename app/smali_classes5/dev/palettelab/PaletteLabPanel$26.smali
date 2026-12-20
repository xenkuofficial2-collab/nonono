.class Ldev/palettelab/PaletteLabPanel$26;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel;->buildEditor()Landroid/view/View;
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
    .line 568
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$26;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .prologue
    .line 568
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$26;->this$0:Ldev/palettelab/PaletteLabPanel;

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$26;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;
    invoke-static {v1}, Ldev/palettelab/PaletteLabPanel;->access$2500(Ldev/palettelab/PaletteLabPanel;)Ljava/util/List;

    move-result-object v1

    invoke-static {v1}, Ldev/palettelab/PaletteCore;->exportAeScript(Ljava/util/List;)Ljava/lang/String;

    move-result-object v1

    # invokes: Ldev/palettelab/PaletteLabPanel;->copy(Ljava/lang/String;)V
    invoke-static {v0, v1}, Ldev/palettelab/PaletteLabPanel;->access$3300(Ldev/palettelab/PaletteLabPanel;Ljava/lang/String;)V

    return-void
.end method
