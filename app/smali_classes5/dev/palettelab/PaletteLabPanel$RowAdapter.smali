.class Ldev/palettelab/PaletteLabPanel$RowAdapter;
.super Landroid/widget/BaseAdapter;
.source "PaletteLabPanel.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ldev/palettelab/PaletteLabPanel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "RowAdapter"
.end annotation


# instance fields
.field rows:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List",
            "<",
            "Ldev/palettelab/PaletteLabPanel$Row;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Ldev/palettelab/PaletteLabPanel;


# direct methods
.method private constructor <init>(Ldev/palettelab/PaletteLabPanel;)V
    .registers 3

    .prologue
    .line 745
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$RowAdapter;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 746
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Ldev/palettelab/PaletteLabPanel$RowAdapter;->rows:Ljava/util/List;

    return-void
.end method

.method synthetic constructor <init>(Ldev/palettelab/PaletteLabPanel;Ldev/palettelab/PaletteLabPanel$1;)V
    .registers 3

    .prologue
    .line 745
    invoke-direct {p0, p1}, Ldev/palettelab/PaletteLabPanel$RowAdapter;-><init>(Ldev/palettelab/PaletteLabPanel;)V

    return-void
.end method


# virtual methods
.method public getCount()I
    .registers 2

    .prologue
    .line 747
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$RowAdapter;->rows:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .registers 3

    .prologue
    .line 748
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$RowAdapter;->rows:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public getItemId(I)J
    .registers 4

    .prologue
    .line 749
    int-to-long v0, p1

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .registers 15

    .prologue
    const/4 v1, -0x2

    const/high16 v4, 0x41800000    # 16.0f

    const/high16 v5, 0x40a00000    # 5.0f

    const/4 v10, 0x1

    const/4 v6, 0x0

    .line 752
    if-nez p2, :cond_91

    .line 753
    new-instance p2, Landroid/widget/LinearLayout;

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$RowAdapter;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p2, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 754
    invoke-virtual {p2, v10}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 755
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$RowAdapter;->this$0:Ldev/palettelab/PaletteLabPanel;

    # invokes: Ldev/palettelab/PaletteLabPanel;->dpi(F)I
    invoke-static {v0, v4}, Ldev/palettelab/PaletteLabPanel;->access$4000(Ldev/palettelab/PaletteLabPanel;F)I

    move-result v0

    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel$RowAdapter;->this$0:Ldev/palettelab/PaletteLabPanel;

    # invokes: Ldev/palettelab/PaletteLabPanel;->dpi(F)I
    invoke-static {v2, v5}, Ldev/palettelab/PaletteLabPanel;->access$4000(Ldev/palettelab/PaletteLabPanel;F)I

    move-result v2

    iget-object v3, p0, Ldev/palettelab/PaletteLabPanel$RowAdapter;->this$0:Ldev/palettelab/PaletteLabPanel;

    # invokes: Ldev/palettelab/PaletteLabPanel;->dpi(F)I
    invoke-static {v3, v4}, Ldev/palettelab/PaletteLabPanel;->access$4000(Ldev/palettelab/PaletteLabPanel;F)I

    move-result v3

    iget-object v4, p0, Ldev/palettelab/PaletteLabPanel$RowAdapter;->this$0:Ldev/palettelab/PaletteLabPanel;

    # invokes: Ldev/palettelab/PaletteLabPanel;->dpi(F)I
    invoke-static {v4, v5}, Ldev/palettelab/PaletteLabPanel;->access$4000(Ldev/palettelab/PaletteLabPanel;F)I

    move-result v4

    invoke-virtual {p2, v0, v2, v3, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 756
    new-instance v8, Ldev/palettelab/StripView;

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$RowAdapter;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {v8, v0}, Ldev/palettelab/StripView;-><init>(Landroid/content/Context;)V

    .line 757
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x1

    iget-object v3, p0, Ldev/palettelab/PaletteLabPanel$RowAdapter;->this$0:Ldev/palettelab/PaletteLabPanel;

    const/high16 v4, 0x42580000    # 54.0f

    # invokes: Ldev/palettelab/PaletteLabPanel;->dpi(F)I
    invoke-static {v3, v4}, Ldev/palettelab/PaletteLabPanel;->access$4000(Ldev/palettelab/PaletteLabPanel;F)I

    move-result v3

    invoke-direct {v0, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p2, v8, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 758
    new-instance v9, Landroid/widget/TextView;

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$RowAdapter;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {v9, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 759
    const v0, -0x65635b

    invoke-virtual {v9, v0}, Landroid/widget/TextView;->setTextColor(I)V

    const/high16 v0, 0x41300000    # 11.0f

    invoke-virtual {v9, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 760
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$RowAdapter;->this$0:Ldev/palettelab/PaletteLabPanel;

    const/4 v3, 0x0

    const/4 v4, 0x4

    const/4 v5, 0x2

    move v2, v1

    move v7, v6

    # invokes: Ldev/palettelab/PaletteLabPanel;->lp(IIFIIII)Landroid/widget/LinearLayout$LayoutParams;
    invoke-static/range {v0 .. v7}, Ldev/palettelab/PaletteLabPanel;->access$4100(Ldev/palettelab/PaletteLabPanel;IIFIIII)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v0

    invoke-virtual {p2, v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 761
    const/4 v0, 0x2

    new-array v0, v0, [Ljava/lang/Object;

    aput-object v8, v0, v6

    aput-object v9, v0, v10

    invoke-virtual {p2, v0}, Landroid/widget/LinearLayout;->setTag(Ljava/lang/Object;)V

    .line 765
    :goto_70
    invoke-virtual {p2}, Landroid/widget/LinearLayout;->getTag()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/Object;

    .line 766
    aget-object v1, v0, v6

    check-cast v1, Ldev/palettelab/StripView;

    aget-object v0, v0, v10

    check-cast v0, Landroid/widget/TextView;

    .line 767
    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel$RowAdapter;->rows:Ljava/util/List;

    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldev/palettelab/PaletteLabPanel$Row;

    .line 768
    iget-object v3, v2, Ldev/palettelab/PaletteLabPanel$Row;->cols:[Ljava/lang/String;

    invoke-virtual {v1, v3}, Ldev/palettelab/StripView;->setColors([Ljava/lang/String;)V

    .line 769
    iget-object v1, v2, Ldev/palettelab/PaletteLabPanel$Row;->name:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 770
    return-object p2

    .line 763
    :cond_91
    check-cast p2, Landroid/widget/LinearLayout;

    goto :goto_70
.end method
