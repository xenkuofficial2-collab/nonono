.class Ldev/palettelab/PaletteLabPanel$20;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Landroid/text/TextWatcher;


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
    .line 527
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$20;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .registers 5

    .prologue
    .line 531
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$20;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->setting:Z
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$1600(Ldev/palettelab/PaletteLabPanel;)Z

    move-result v0

    if-eqz v0, :cond_9

    .line 534
    :cond_8
    :goto_8
    return-void

    .line 532
    :cond_9
    invoke-interface {p1}, Landroid/text/Editable;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    .line 533
    invoke-static {v0}, Ldev/palettelab/PaletteCore;->validHex(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_8

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$20;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;
    invoke-static {v1}, Ldev/palettelab/PaletteLabPanel;->access$2500(Ldev/palettelab/PaletteLabPanel;)Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel$20;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->sel:I
    invoke-static {v2}, Ldev/palettelab/PaletteLabPanel;->access$2400(Ldev/palettelab/PaletteLabPanel;)I

    move-result v2

    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1, v2, v0}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$20;->this$0:Ldev/palettelab/PaletteLabPanel;

    # invokes: Ldev/palettelab/PaletteLabPanel;->drawEditorLight()V
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$2800(Ldev/palettelab/PaletteLabPanel;)V

    goto :goto_8
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .registers 5

    .prologue
    .line 528
    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .registers 5

    .prologue
    .line 529
    return-void
.end method
