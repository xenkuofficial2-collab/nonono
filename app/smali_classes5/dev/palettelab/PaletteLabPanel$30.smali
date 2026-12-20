.class Ldev/palettelab/PaletteLabPanel$30;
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
    .line 587
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$30;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 6

    .prologue
    .line 589
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.OPEN_DOCUMENT"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 590
    const-string v1, "android.intent.category.OPENABLE"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "*/*"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 591
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$30;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->host:Landroid/app/Activity;
    invoke-static {v1}, Ldev/palettelab/PaletteLabPanel;->access$1100(Ldev/palettelab/PaletteLabPanel;)Landroid/app/Activity;

    move-result-object v1

    const/4 v2, 0x3

    iget-object v3, p0, Ldev/palettelab/PaletteLabPanel$30;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-static {v1, v0, v2, v3}, Ldev/palettelab/PickerActivity;->launch(Landroid/app/Activity;Landroid/content/Intent;ILdev/palettelab/PickerActivity$Callback;)V

    .line 592
    return-void
.end method
