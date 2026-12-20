.class Ldev/palettelab/PaletteLabPanel$16;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel;->buildDiscover()Landroid/view/View;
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
    .line 482
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$16;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .registers 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView",
            "<*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .prologue
    .line 484
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$16;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->discoverList:Landroid/widget/ListView;
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$2100(Ldev/palettelab/PaletteLabPanel;)Landroid/widget/ListView;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/ListView;->getHeaderViewsCount()I

    move-result v0

    sub-int v0, p3, v0

    .line 485
    if-ltz v0, :cond_35

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$16;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->discoverAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;
    invoke-static {v1}, Ldev/palettelab/PaletteLabPanel;->access$2200(Ldev/palettelab/PaletteLabPanel;)Ldev/palettelab/PaletteLabPanel$RowAdapter;

    move-result-object v1

    iget-object v1, v1, Ldev/palettelab/PaletteLabPanel$RowAdapter;->rows:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_35

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$16;->this$0:Ldev/palettelab/PaletteLabPanel;

    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel$16;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->discoverAdapter:Ldev/palettelab/PaletteLabPanel$RowAdapter;
    invoke-static {v2}, Ldev/palettelab/PaletteLabPanel;->access$2200(Ldev/palettelab/PaletteLabPanel;)Ldev/palettelab/PaletteLabPanel$RowAdapter;

    move-result-object v2

    iget-object v2, v2, Ldev/palettelab/PaletteLabPanel$RowAdapter;->rows:Ljava/util/List;

    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldev/palettelab/PaletteLabPanel$Row;

    iget-object v0, v0, Ldev/palettelab/PaletteLabPanel$Row;->cols:[Ljava/lang/String;

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    # invokes: Ldev/palettelab/PaletteLabPanel;->openInEditor(Ljava/util/List;)V
    invoke-static {v1, v0}, Ldev/palettelab/PaletteLabPanel;->access$2300(Ldev/palettelab/PaletteLabPanel;Ljava/util/List;)V

    .line 486
    :cond_35
    return-void
.end method
