.class Ldev/palettelab/PaletteLabPanel$35;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel;->drawChips()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/palettelab/PaletteLabPanel;

.field final synthetic val$m:Ljava/lang/String;


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteLabPanel;Ljava/lang/String;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 726
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$35;->this$0:Ldev/palettelab/PaletteLabPanel;

    iput-object p2, p0, Ldev/palettelab/PaletteLabPanel$35;->val$m:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .prologue
    .line 727
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$35;->this$0:Ldev/palettelab/PaletteLabPanel;

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$35;->val$m:Ljava/lang/String;

    # setter for: Ldev/palettelab/PaletteLabPanel;->mood:Ljava/lang/String;
    invoke-static {v0, v1}, Ldev/palettelab/PaletteLabPanel;->access$4502(Ldev/palettelab/PaletteLabPanel;Ljava/lang/String;)Ljava/lang/String;

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$35;->this$0:Ldev/palettelab/PaletteLabPanel;

    const/16 v1, 0x28

    # setter for: Ldev/palettelab/PaletteLabPanel;->shown:I
    invoke-static {v0, v1}, Ldev/palettelab/PaletteLabPanel;->access$1802(Ldev/palettelab/PaletteLabPanel;I)I

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$35;->this$0:Ldev/palettelab/PaletteLabPanel;

    # invokes: Ldev/palettelab/PaletteLabPanel;->drawChips()V
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$4600(Ldev/palettelab/PaletteLabPanel;)V

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$35;->this$0:Ldev/palettelab/PaletteLabPanel;

    # invokes: Ldev/palettelab/PaletteLabPanel;->refreshDiscover()V
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$1900(Ldev/palettelab/PaletteLabPanel;)V

    return-void
.end method
