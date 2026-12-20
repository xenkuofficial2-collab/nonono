.class Ldev/palettelab/PaletteLabPanel$32;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel;->buildSaved()Landroid/view/View;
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
    .line 603
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$32;->this$0:Ldev/palettelab/PaletteLabPanel;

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
    .line 605
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$32;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->savedList:Landroid/widget/ListView;
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$3800(Ldev/palettelab/PaletteLabPanel;)Landroid/widget/ListView;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/ListView;->getHeaderViewsCount()I

    move-result v0

    sub-int v0, p3, v0

    .line 606
    if-ltz v0, :cond_2b

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$32;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;
    invoke-static {v1}, Ldev/palettelab/PaletteLabPanel;->access$3900(Ldev/palettelab/PaletteLabPanel;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_2b

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$32;->this$0:Ldev/palettelab/PaletteLabPanel;

    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel$32;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;
    invoke-static {v2}, Ldev/palettelab/PaletteLabPanel;->access$3900(Ldev/palettelab/PaletteLabPanel;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    # invokes: Ldev/palettelab/PaletteLabPanel;->openInEditor(Ljava/util/List;)V
    invoke-static {v1, v0}, Ldev/palettelab/PaletteLabPanel;->access$2300(Ldev/palettelab/PaletteLabPanel;Ljava/util/List;)V

    .line 607
    :cond_2b
    return-void
.end method
