.class Ldev/palettelab/PaletteLabPanel$21;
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
    .line 361
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$21;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 6

    .prologue
    .line 361
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$21;->this$0:Ldev/palettelab/PaletteLabPanel;

    const-string v1, "image/png"

    const-string v2, "palette.png"

    iget-object v3, p0, Ldev/palettelab/PaletteLabPanel$21;->this$0:Ldev/palettelab/PaletteLabPanel;

    # invokes: Ldev/palettelab/PaletteLabPanel;->pngBytes()[B
    invoke-static {v3}, Ldev/palettelab/PaletteLabPanel;->access$2600(Ldev/palettelab/PaletteLabPanel;)[B

    move-result-object v3

    # invokes: Ldev/palettelab/PaletteLabPanel;->saveFile(Ljava/lang/String;Ljava/lang/String;[B)V
    invoke-static {v0, v1, v2, v3}, Ldev/palettelab/PaletteLabPanel;->access$2500(Ldev/palettelab/PaletteLabPanel;Ljava/lang/String;Ljava/lang/String;[B)V

    return-void
.end method
