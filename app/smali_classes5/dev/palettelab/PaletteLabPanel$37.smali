.class Ldev/palettelab/PaletteLabPanel$37;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel;->shapeCard(ILdev/palettelab/Detector$Region;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/palettelab/PaletteLabPanel;

.field final synthetic val$idx:I


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteLabPanel;I)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 780
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$37;->this$0:Ldev/palettelab/PaletteLabPanel;

    iput p2, p0, Ldev/palettelab/PaletteLabPanel$37;->val$idx:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .prologue
    .line 780
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$37;->this$0:Ldev/palettelab/PaletteLabPanel;

    iget v1, p0, Ldev/palettelab/PaletteLabPanel$37;->val$idx:I

    # invokes: Ldev/palettelab/PaletteLabPanel;->selectRegion(I)V
    invoke-static {v0, v1}, Ldev/palettelab/PaletteLabPanel;->access$4800(Ldev/palettelab/PaletteLabPanel;I)V

    return-void
.end method
