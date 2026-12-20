.class Ldev/palettelab/PaletteLabPanel$18;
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
    .line 519
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$18;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 7

    .prologue
    .line 520
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$18;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->sel:I
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$2400(Ldev/palettelab/PaletteLabPanel;)I

    move-result v0

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$18;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;
    invoke-static {v1}, Ldev/palettelab/PaletteLabPanel;->access$2500(Ldev/palettelab/PaletteLabPanel;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    if-ge v0, v1, :cond_64

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$18;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$2500(Ldev/palettelab/PaletteLabPanel;)Ljava/util/List;

    move-result-object v0

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$18;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->sel:I
    invoke-static {v1}, Ldev/palettelab/PaletteLabPanel;->access$2400(Ldev/palettelab/PaletteLabPanel;)I

    move-result v1

    add-int/lit8 v1, v1, 0x1

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$18;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;
    invoke-static {v1}, Ldev/palettelab/PaletteLabPanel;->access$2500(Ldev/palettelab/PaletteLabPanel;)Ljava/util/List;

    move-result-object v2

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$18;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->sel:I
    invoke-static {v1}, Ldev/palettelab/PaletteLabPanel;->access$2400(Ldev/palettelab/PaletteLabPanel;)I

    move-result v1

    add-int/lit8 v3, v1, 0x1

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$18;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;
    invoke-static {v1}, Ldev/palettelab/PaletteLabPanel;->access$2500(Ldev/palettelab/PaletteLabPanel;)Ljava/util/List;

    move-result-object v1

    iget-object v4, p0, Ldev/palettelab/PaletteLabPanel$18;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->sel:I
    invoke-static {v4}, Ldev/palettelab/PaletteLabPanel;->access$2400(Ldev/palettelab/PaletteLabPanel;)I

    move-result v4

    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v2, v3, v1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$18;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->cur:Ljava/util/List;
    invoke-static {v1}, Ldev/palettelab/PaletteLabPanel;->access$2500(Ldev/palettelab/PaletteLabPanel;)Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel$18;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->sel:I
    invoke-static {v2}, Ldev/palettelab/PaletteLabPanel;->access$2400(Ldev/palettelab/PaletteLabPanel;)I

    move-result v2

    invoke-interface {v1, v2, v0}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$18;->this$0:Ldev/palettelab/PaletteLabPanel;

    # operator++ for: Ldev/palettelab/PaletteLabPanel;->sel:I
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$2408(Ldev/palettelab/PaletteLabPanel;)I

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$18;->this$0:Ldev/palettelab/PaletteLabPanel;

    # invokes: Ldev/palettelab/PaletteLabPanel;->drawEditor()V
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$2600(Ldev/palettelab/PaletteLabPanel;)V

    :cond_64
    return-void
.end method
