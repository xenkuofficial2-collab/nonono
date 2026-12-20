.class Ldev/palettelab/PaletteLabPanel$29;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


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
    .line 584
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$29;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 7

    .prologue
    .line 585
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$29;->this$0:Ldev/palettelab/PaletteLabPanel;

    const-string v1, "application/json"

    const-string v2, "saved-palettes.json"

    iget-object v3, p0, Ldev/palettelab/PaletteLabPanel$29;->this$0:Ldev/palettelab/PaletteLabPanel;

    # invokes: Ldev/palettelab/PaletteLabPanel;->savedJson()Ljava/lang/String;
    invoke-static {v3}, Ldev/palettelab/PaletteLabPanel;->access$3600(Ldev/palettelab/PaletteLabPanel;)Ljava/lang/String;

    move-result-object v3

    # getter for: Ldev/palettelab/PaletteLabPanel;->UTF8:Ljava/nio/charset/Charset;
    invoke-static {}, Ldev/palettelab/PaletteLabPanel;->access$600()Ljava/nio/charset/Charset;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v3

    # invokes: Ldev/palettelab/PaletteLabPanel;->saveFile(Ljava/lang/String;Ljava/lang/String;[B)V
    invoke-static {v0, v1, v2, v3}, Ldev/palettelab/PaletteLabPanel;->access$3400(Ldev/palettelab/PaletteLabPanel;Ljava/lang/String;Ljava/lang/String;[B)V

    return-void
.end method
