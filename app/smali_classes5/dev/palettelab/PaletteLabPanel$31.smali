.class Ldev/palettelab/PaletteLabPanel$31;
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
    .line 594
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$31;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .prologue
    .line 594
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$31;->this$0:Ldev/palettelab/PaletteLabPanel;

    # invokes: Ldev/palettelab/PaletteLabPanel;->showAbout()V
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$3700(Ldev/palettelab/PaletteLabPanel;)V

    return-void
.end method
