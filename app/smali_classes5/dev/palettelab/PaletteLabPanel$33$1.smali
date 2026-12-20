.class Ldev/palettelab/PaletteLabPanel$33$1;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel$33;->onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Ldev/palettelab/PaletteLabPanel$33;

.field final synthetic val$i:I


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteLabPanel$33;I)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 615
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$33$1;->this$1:Ldev/palettelab/PaletteLabPanel$33;

    iput p2, p0, Ldev/palettelab/PaletteLabPanel$33$1;->val$i:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .registers 5

    .prologue
    .line 616
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$33$1;->this$1:Ldev/palettelab/PaletteLabPanel$33;

    iget-object v0, v0, Ldev/palettelab/PaletteLabPanel$33;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->saved:Ljava/util/List;
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$3900(Ldev/palettelab/PaletteLabPanel;)Ljava/util/List;

    move-result-object v0

    iget v1, p0, Ldev/palettelab/PaletteLabPanel$33$1;->val$i:I

    invoke-interface {v0, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$33$1;->this$1:Ldev/palettelab/PaletteLabPanel$33;

    iget-object v0, v0, Ldev/palettelab/PaletteLabPanel$33;->this$0:Ldev/palettelab/PaletteLabPanel;

    # invokes: Ldev/palettelab/PaletteLabPanel;->persistSaved()V
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$4000(Ldev/palettelab/PaletteLabPanel;)V

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$33$1;->this$1:Ldev/palettelab/PaletteLabPanel$33;

    iget-object v0, v0, Ldev/palettelab/PaletteLabPanel$33;->this$0:Ldev/palettelab/PaletteLabPanel;

    # invokes: Ldev/palettelab/PaletteLabPanel;->refreshSaved()V
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$4100(Ldev/palettelab/PaletteLabPanel;)V

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$33$1;->this$1:Ldev/palettelab/PaletteLabPanel$33;

    iget-object v0, v0, Ldev/palettelab/PaletteLabPanel$33;->this$0:Ldev/palettelab/PaletteLabPanel;

    # invokes: Ldev/palettelab/PaletteLabPanel;->drawEditorLight()V
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$2800(Ldev/palettelab/PaletteLabPanel;)V

    return-void
.end method
