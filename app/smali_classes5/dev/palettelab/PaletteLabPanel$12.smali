.class Ldev/palettelab/PaletteLabPanel$12;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel;->buildDetect()Landroid/view/View;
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
    .line 407
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$12;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .prologue
    .line 408
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$12;->this$0:Ldev/palettelab/PaletteLabPanel;

    const/4 v1, 0x1

    # invokes: Ldev/palettelab/PaletteLabPanel;->showPage(I)V
    invoke-static {v0, v1}, Ldev/palettelab/PaletteLabPanel;->access$900(Ldev/palettelab/PaletteLabPanel;I)V

    return-void
.end method
