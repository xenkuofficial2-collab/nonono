.class Ldev/palettelab/PaletteLabPanel$22;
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
    .line 558
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$22;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .prologue
    .line 558
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$22;->this$0:Ldev/palettelab/PaletteLabPanel;

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$22;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->pv:I
    invoke-static {v1}, Ldev/palettelab/PaletteLabPanel;->access$3200(Ldev/palettelab/PaletteLabPanel;)I

    move-result v1

    add-int/lit8 v1, v1, 0x4

    add-int/lit8 v1, v1, -0x1

    rem-int/lit8 v1, v1, 0x4

    # setter for: Ldev/palettelab/PaletteLabPanel;->pv:I
    invoke-static {v0, v1}, Ldev/palettelab/PaletteLabPanel;->access$3202(Ldev/palettelab/PaletteLabPanel;I)I

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$22;->this$0:Ldev/palettelab/PaletteLabPanel;

    # invokes: Ldev/palettelab/PaletteLabPanel;->drawEditorLight()V
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$2800(Ldev/palettelab/PaletteLabPanel;)V

    return-void
.end method
