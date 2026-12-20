package defpackage;

import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Trace;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextStringSimpleElement;
import androidx.compose.material3.MinimumInteractiveModifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_IbZHUkiv {
    public static PKZt48 AAWjF6fH;
    public static jpJVk ADIKda;
    public static PKZt48 QVd7WzeM;
    public static PKZt48 pCMOplmOO;
    public static final PoseTrack_I5TUgJER f6rOkeW = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(8, 0), false, 1348015270);
    public static final float[] whjgU = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f};
    public static final long[] ezDzCv6 = {-6499023860262858360L, -3512093806901185046L, -9112587656954322510L, -6779048552765515233L, -3862124672529506138L, -215969822234494768L, -7052510166537641086L, -4203951689744663454L, -643253593753441413L, -7319562523736982739L, -4537767136243840520L, -1060522901877412746L, -7580355841314464822L, -4863758783215693124L, -1468012460592228501L, -7835036815511224669L, -5182110000961642932L, -1865951482774665761L, -8083748704375247957L, -5492999862041672042L, -2254563809124702148L, -8326631408344020699L, -5796603242002637969L, -2634068034075909558L, -8563821548938525330L, -6093090917745768758L, -3004677628754823043L, -8795452545612846258L, -6382629663588669919L, -3366601061058449494L, -9021654690802612790L, -6665382345075878084L, -3720041912917459700L, -38366372719436721L, -6941508010590729807L, -4065198994811024355L, -469812725086392539L, -7211161980820077193L, -4402266457597708587L, -891147053569747830L, -7474495936122174250L, -4731433901725329908L, -1302606358729274481L, -7731658001846878407L, -5052886483881210105L, -1704422086424124727L, -7982792831656159810L, -5366805021142811859L, -2096820258001126919L, -8228041688891786181L, -5673366092687344822L, -2480021597431793123L, -8467542526035952558L, -5972742139117552794L, -2854241655469553088L, -8701430062309552536L, -6265101559459552766L, -3219690930897053053L, -8929835859451740015L, -6550608805887287114L, -3576574988931720989L, -9152888395723407474L, -6829424476226871438L, -3925094576856201394L, -294682202642863838L, -7101705404292871755L, -4265445736938701790L, -720121152745989333L, -7367604748107325189L, -4597819916706768583L, -1135588877456072824L, -7627272076051127371L, -4922404076636521310L, -1541319077368263733L, -7880853450996246689L, -5239380795317920458L, -1937539975720012668L, -8128491512466089774L, -5548928372155224313L, -2324474446766642487L, -8370325556870233411L, -5851220927660403859L, -2702340141148116920L, -8606491615858654931L, -6146428501395930760L, -3071349608317525546L, -8837122532839535322L, -6434717147622031249L, -3431710416100151157L, -9062348037703676329L, -6716249028702207507L, -3783625267450371480L, -117845565885576446L, -6991182506319567135L, -4127292114472071014L, -547429124662700864L, -7259672230555269896L, -4462904269766699466L, -966944318780986428L, -7521869226879198374L, -4790650515171610063L, -1376627125537124675L, -7777920981101784778L, -5110715207949843068L, -1776707991509915931L, -8027971522334779313L, -5423278384491086237L, -2167411962186469893L, -8272161504007625539L, -5728515861582144020L, -2548958808550292121L, -8510628282985014432L, -6026599335303880135L, -2921563150702462265L, -8743505996830120772L, -6317696477610263061L, -3285434578585440922L, -8970925639256982432L, -6601971030643840136L, -3640777769877412266L, -9193015133814464522L, -6879582898840692749L, -3987792605123478032L, -373054737976959636L, -7150688238876681629L, -4326674280168464132L, -796656831783192261L, -7415439547505577019L, -4657613415954583370L, -1210330751515841308L, -7673985747338482674L, -4980796165745715438L, -1614309188754756393L, -7926472270612804602L, -5296404319838617848L, -2008819381370884406L, -8173041140997884610L, -5604615407819967859L, -2394083241347571919L, -8413831053483314306L, -5905602798426754978L, -2770317479606055818L, -8648977452394866743L, -6199535797066195524L, -3137733727905356501L, -8878612607581929669L, -6486579741050024183L, -3496538657885142324L, -9102865688819295809L, -6766896092596731857L, -3846934097318526917L, -196981603220770742L, -7040642529654063570L, -4189117143640191558L, -624710411122851544L, -7307973034592864071L, -4523280274813692185L, -1042414325089727327L, -7569037980822161435L, -4849611457600313890L, -1450328303573004458L, -7823984217374209643L, -5168294253290374149L, -1848681798185579782L, -8072955151507069220L, -5479507920956448621L, -2237698882768172872L, -8316090829371189901L, -5783427518286599473L, -2617598379430861437L, -8553528014785370254L, -6080224000054324913L, -2988593981640518238L, -8785400266166405755L, -6370064314280619289L, -3350894374423386208L, -9011838011655698236L, -6653111496142234891L, -3704703351750405709L, -19193171260619233L, -6929524759678968877L, -4050219931171323192L, -451088895536766085L, -7199459587351560659L, -4387638465762062920L, -872862063775190746L, -7463067817500576073L, -4717148753448332187L, -1284749923383027329L, -7720497729755473937L, -5038936143766954517L, -1686984161281305242L, -7971894128441897632L, -5353181642124984136L, -2079791034228842266L, -8217398424034108273L, -5660062011615247437L, -2463391496091671392L, -8457148712698376476L, -5959749872445582691L, -2838001322129590460L, -8691279853972075893L, -6252413799037706963L, -3203831230369745799L, -8919923546622172981L, -6538218414850328322L, -3561087000135522498L, -9143208402725783417L, -6817324484979841368L, -3909969587797413806L, -275775966319379353L, -7089889006590693952L, -4250675239810979535L, -701658031336336515L, -7356065297226292178L, -4583395603105477319L, -1117558485454458744L, -7616003081050118571L, -4908317832885260310L, -1523711272679187483L, -7869848573065574033L, -5225624697904579637L, -1920344853953336643L, -8117744561361917258L, -5535494683275008668L, -2307682335666372931L, -8359830487432564938L, -5838102090863318269L, -2685941595151759932L, -8596242524610931813L, -6133617137336276863L, -3055335403242958174L, -8827113654667930715L, -6422206049907525490L, -3416071543957018958L, -9052573742614218705L, -6704031159840385477L, -3768352931373093942L, -98755145788979524L, -6979250993759194058L, -4112377723771604669L, -528786136287117932L, -7248020362820530564L, -4448339435098275301L, -948738275445456222L, -7510490449794491995L, -4776427043815727089L, -1358847786342270957L, -7766808894105001205L, -5096825099203863602L, -1759345355577441598L, -8017119874876982855L, -5409713825168840664L, -2150456263033662926L, -8261564192037121185L, -5715269221619013577L, -2532400508596379068L, -8500279345513818773L, -6013663163464885563L, -2905392935903719049L, -8733399612580906262L, -6305063497298744923L, -3269643353196043250L, -8961056123388608887L, -6589634135808373205L, -3625356651333078602L, -9183376934724255983L, -6867535149977932074L, -3972732919045027189L, -354230130378896082L, -7138922859127891907L, -4311967555482476980L, -778273425925708321L, -7403949918844649557L, -4643251380128424042L, -1192378206733142148L, -7662765406849295699L, -4966770740134231719L, -1596777406740401745L, -7915514906853832947L, -5282707615139903279L, -1991698500497491195L, -8162340590452013853L, -5591239719637629412L, -2377363631119648861L, -8403381297090862394L, -5892540602936190089L, -2753989735242849707L, -8638772612167862923L, -6186779746782440750L, -3121788665050663033L, -8868646943297746252L, -6474122660694794911L, -3480967307441105734L, -9093133594791772940L, -6754730975062328271L, -3831727700400522434L, -177973607073265139L, -7028762532061872568L, -4174267146649952806L, -606147914885053103L, -7296371474444240046L, -4508778324627912153L, -1024286887357502287L, -7557708332239520786L, -4835449396872013078L, -1432625727662628443L, -7812920107430224633L, -5154464115860392887L, -1831394126398103205L, -8062150356639896359L, -5466001927372482545L, -2220816390788215277L, -8305539271883716405L, -5770238071427257602L, -2601111570856684098L, -8543223759426509417L, -6067343680855748868L, -2972493582642298180L, -8775337516792518219L, -6357485877563259869L, -3335171328526686933L, -9002011107970261189L, -6640827866535438582L, -3689348814741910324L, Long.MIN_VALUE, -6917529027641081856L, -4035225266123964416L, -432345564227567616L, -7187745005283311616L, -4372995238176751616L, -854558029293551616L, -7451627795949551616L, -4702848726509551616L, -1266874889709551616L, -7709325833709551616L, -5024971273709551616L, -1669528073709551616L, -7960984073709551616L, -5339544073709551616L, -2062744073709551616L, -8206744073709551616L, -5646744073709551616L, -2446744073709551616L, -8446744073709551616L, -5946744073709551616L, -2821744073709551616L, -8681119073709551616L, -6239712823709551616L, -3187955011209551616L, -8910000909647051616L, -6525815118631426616L, -3545582879861895366L, -9133518327554766460L, -6805211891016070171L, -3894828845342699810L, -256850038250986858L, -7078060301547948643L, -4235889358507547899L, -683175679707046970L, -7344513827457986212L, -4568956265895094861L, -1099509313941480672L, -7604722348854507276L, -4894216917640746191L, -1506085128623544835L, -7858832233030797378L, -5211854272861108819L, -1903131822648998119L, -8106986416796705681L, -5522047002568494197L, -2290872734783229842L, -8349324486880600507L, -5824969590173362730L, -2669525969289315508L, -8585982758446904049L, -6120792429631242157L, -3039304518611664792L, -8817094351773372351L, -6409681921289327535L, -3400416383184271515L, -9042789267131251553L, -6691800565486676537L, -3753064688430957767L, -79644842111309304L, -6967307053960650171L, -4097447799023424810L, -510123730351893109L, -7236356359111015049L, -4433759430461380907L, -930513269649338230L, -7499099821171918250L, -4762188758037509908L, -1341049929119499481L, -7755685233340769032L, -5082920523248573386L, -1741964635633328828L, -8006256924911912374L, -5396135137712502563L, -2133482903713240300L, -8250955842461857044L, -5702008784649933400L, -2515824962385028846L, -8489919629131724885L, -6000713517987268202L, -2889205879056697349L, -8723282702051517699L, -6292417359137009220L, -3253835680493873621L, -8951176327949752869L, -6577284391509803182L, -3609919470959866074L, -9173728696990998152L, -6855474852811359786L, -3957657547586811828L, -335385916056126881L, -7127145225176161157L, -4297245513042813542L, -759870872876129024L, -7392448323188662496L, -4628874385558440216L, -1174406963520662366L, -7651533379841495835L, -4952730706374481889L, -1579227364540714458L, -7904546130479028392L, -5268996644671397586L, -1974559787411859078L, -8151628894773493780L, -5577850100039479321L, -2360626606621961247L, -8392920656779807636L, -5879464802547371641L, -2737644984756826647L, -8628557143114098510L, -6174010410465235234L, -3105826994654156138L, -8858670899299929442L, -6461652605697523899L, -3465379738694516970L, -9083391364325154962L, -6742553186979055799L, -3816505465296431844L, -158945813193151901L, -7016870160886801794L, -4159401682681114339L, -587566084924005019L, -7284757830718584993L, -4494261269970843337L, -1006140569036166268L, -7546366883288685774L, -4821272585683469313L, -1414904713676948737L, -7801844473689174817L, -5140619573684080617L, -1814088448677712867L, -8051334308064652398L, -5452481866653427593L, -2203916314889396588L, -8294976724446954723L, -5757034887131305500L, -2584607590486743971L, -8532908771695296838L, -6054449946191733143L, -2956376414312278525L, -8765264286586255934L, -6344894339805432014L, -3319431906329402113L, -8992173969096958177L, -6628531442943809817L, -3673978285252374367L, -9213765455923815836L, -6905520801477381891L, -4020214983419339459L, -413582710846786420L, -7176018221920323369L, -4358336758973016307L, -836234930288882479L, -7440175859071633406L, -4688533805412153853L, -1248981238337804412L, -7698142301602209614L, -5010991858575374113L, -1652053804791829737L, -7950062655635975442L, -5325892301117581398L, -2045679357969588844L, -8196078626372074883L, -5633412264537705700L, -2430079312244744221L, -8436328597794046994L, -5933724728815170839L, -2805469892591575644L, -8670947710510816634L, -6226998619711132888L, -3172062256211528206L, -8900067937773286985L, -6513398903789220827L, -3530062611309138130L, -9123818159709293187L, -6793086681209228580L, -3879672333084147821L, -237904397927796872L, -7066219276345954901L, -4221088077005055722L, -664674077828931749L, -7332950326284164199L, -4554501889427817345L, -1081441343357383777L, -7593429867239446717L, -4880101315621920492L, -1488440626100012711L, -7847804418953589800L, -5198069505264599346L, -1885900863153361279L, -8096217067111932656L, -5508585315462527915L, -2274045625900771990L, -8338807543829064350L, -5811823411358942533L, -2653093245771290262L, -8575712306248138270L, -6107954364382784934L, -3023256937051093263L, -8807064613298015146L, -6397144748195131028L, -3384744916816525881L, -9032994600651410532L, -6679557232386875260L, -3737760522056206171L, -60514634142869810L, -6955350673980375487L, -4082502324048081455L, -491441886632713915L, -7224680206786528053L, -4419164240055772162L, -912269281642327298L, -7487697328667536418L, -4747935642407032618L, -1323233534581402868L, -7744549986754458649L, -5069001465015685407L, -1724565812842218855L, -7995382660667468640L, -5382542307406947896L, -2116491865831296966L, -8240336443785642460L, -5688734536304665171L, -2499232151953443560L, -8479549122611984081L, -5987750384837592197L, -2873001962619602342L, -8713155254278333320L, -6279758049420528746L, -3238011543348273028L, -8941286242233752499L, -6564921784364802720L, -3594466212028615495L, -9164070410158966541L, -6843401994271320272L, -3942566474411762436L, -316522074587315140L, -7115355324258153819L, -4282508136895304370L, -741449152691742558L, -7380934748073420955L, -4614482416664388289L, -1156417002403097458L, -7640289654143017767L, -4938676049251384305L, -1561659043136842477L, -7893565929601608404L, -5255271393574622601L, -1957403223540890347L, -8140906042354138323L, -5564446534515285000L, -2343872149716718346L, -8382449121214030822L, -5866375383090150624L, -2721283210435300376L, -8618331034163144591L, -6161227774276542835L, -3089848699418290639L, -8848684464777513506L, -6449169562544503978L, -3449775934753242068L, -9073638986861858149L, -6730362715149934782L, -3801267375510030573L, -139898200960150313L, -7004965403241175802L, -4144520735624081848L, -568964901102714406L, -7273132090830278360L, -4479729095110460046L, -987975350460687153L, -7535013621679011327L, -4807081008671376254L, -1397165242411832414L, -7790757304148477115L, -5126760611758208489L, -1796764746270372707L, -8040506994060064798L, -5438947724147693094L, -2186998636757228463L, -8284403175614349646L, -5743817951090549153L, -2568086420435798537L, -8522583040413455942L, -6041542782089432023L, -2940242459184402125L, -8755180564631333184L, -6332289687361778576L, -3303676090774835316L, -8982326584375353929L, -6616222212041804507L, -3658591746624867729L, -9204148869281624187L, -6893500068174642330L, -4005189066790915008L, -394800315061255856L, -7164279224554366766L, -4343663012265570553L, -817892746904575288L, -7428711994456441411L, -4674203974643163860L, -1231068949876566920L, -7686947121313936181L, -4996997883215032323L, -1634561335591402499L, -7939129862385708418L, -5312226309554747619L, -2028596868516046619L, -8185402070463610993L};
    public static final f84bunf[] ul9uLJUM = new f84bunf[0];
    public static final StackTraceElement[] l844Z = new StackTraceElement[0];
    public static final a9 UgSSdblux = new a9(1);
    public static final MLInfer_p40 HFMOOd6dn = new MLInfer_p40(26);

    public static List A05T2PMh(ArrayList arrayList, float[] fArr) {
        Graphics_hp nccOKIk2y;
        boolean isEmpty = arrayList.isEmpty();
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        if (isEmpty) {
            return isrlw8zyg;
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Uyu850x6 uyu850x6 = (Uyu850x6) obj;
            arrayList2.add(new j7r8eGMa2(uyu850x6, isrlw8zyg, uyu850x6.UgSSdblux));
        }
        if (arrayList.size() == 1 || (nccOKIk2y = nccOKIk2y(arrayList2, new int[]{Math.max(96, arrayList.size())})) == null) {
            return arrayList2;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + 4);
        y5Wb1RRUB(nccOKIk2y, fArr, arrayList3);
        return arrayList3;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AAWjF6fH(sYfYW syfyw, xxxBs8 xxxbs8, PoseTrack_SJR6O0 sjr6o0, Avma1e avma1e, satMbpofb satmbpofb, pTHZBN5D pthzbn5d, dM6j60 dm6j60, boolean Ads_z, UI_VipWXoCM vipWXoCM, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        xxxBs8 xxxbs82;
        PoseTrack_SJR6O0 sjr6o02;
        int i3;
        int i4;
        pTHZBN5D pthzbn5d2;
        int i5;
        int i6;
        boolean z2;
        UI_VipWXoCM vipWXoCM2;
        pTHZBN5D pthzbn5d3;
        PoseTrack_SJR6O0 sjr6o03;
        dM6j60 dm6j602;
        d1j8kzvbl v1apS;
        dM6j60 dm6j603;
        int i7;
        UI_VipWXoCM f6rOkeW2;
        pTHZBN5D pthzbn5d4;
        boolean z3;
        a9wpCYS.tGbU5au(-2072102870);
        int Ads_i8 = (a9wpCYS.HFMOOd6dn(syfyw) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            xxxbs82 = xxxbs8;
            Ads_i8 |= a9wpCYS.HFMOOd6dn(xxxbs82) ? 32 : 16;
        } else {
            xxxbs82 = xxxbs8;
        }
        if ((i2 & 4) == 0) {
            sjr6o02 = sjr6o0;
            if (a9wpCYS.HFMOOd6dn(sjr6o02)) {
                i3 = 256;
                int UI_i9 = Ads_i8 | i3;
                if ((i & 3072) == 0) {
                    UI_i9 |= a9wpCYS.HFMOOd6dn(avma1e) ? 2048 : 1024;
                }
                int i10 = UI_i9 | 24576;
                i4 = i2 & 64;
                if (i4 == 0) {
                    i10 = 1597440 | UI_i9;
                } else if ((1572864 & i) == 0) {
                    pthzbn5d2 = pthzbn5d;
                    i10 |= a9wpCYS.HFMOOd6dn(pthzbn5d2) ? 1048576 : 524288;
                    i5 = i10 | 373293056;
                    i6 = a9wpCYS.ADIKda(dlg4i) ? 4 : 2;
                    if (a9wpCYS.EdgpIq(i5 & 1, (306783379 & i5) == 306783378 || (i6 & 3) != 2)) {
                        a9wpCYS.nRQYckxJL();
                        int i11 = i & 1;
                        Object obj = FIgRr.f6rOkeW;
                        if (i11 == 0 || a9wpCYS.YjE2wtb2()) {
                            if ((i2 & 4) != 0) {
                                sjr6o03 = kwmO43.f6rOkeW(a9wpCYS);
                                i5 &= -897;
                            } else {
                                sjr6o03 = sjr6o02;
                            }
                            if (i4 != 0) {
                                pthzbn5d2 = EffectDef_kpF3wsvz.f6rOkeW;
                            }
                            httcPZQ f6rOkeW3 = nKjK4vwB.f6rOkeW(a9wpCYS);
                            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(f6rOkeW3);
                            Object NypfFTf = a9wpCYS.NypfFTf();
                            if (HFMOOd6dn2 || NypfFTf == obj) {
                                NypfFTf = new PoseTrack_ij1uMBl(f6rOkeW3);
                                a9wpCYS.IlzY9q(NypfFTf);
                            }
                            dm6j603 = (PoseTrack_ij1uMBl) NypfFTf;
                            i7 = i5 & (-1908408321);
                            f6rOkeW2 = PIkosALTu.f6rOkeW(a9wpCYS);
                            pthzbn5d4 = pthzbn5d2;
                            z3 = true;
                        } else {
                            a9wpCYS.VIhQS3();
                            if ((i2 & 4) != 0) {
                                i5 &= -897;
                            }
                            f6rOkeW2 = vipWXoCM;
                            pthzbn5d4 = pthzbn5d2;
                            i7 = i5 & (-1908408321);
                            sjr6o03 = sjr6o02;
                            dm6j603 = dm6j60;
                            z3 = Ads_z;
                        }
                        a9wpCYS.qLct9R1Ik();
                        int i12 = (i7 & 14) | ((i7 >> 15) & Token.DOT);
                        boolean Ads_z4 = ((((i12 & 14) ^ 6) > 4 && a9wpCYS.HFMOOd6dn(syfyw)) || (i12 & 6) == 4) | ((((i12 & Token.DOT) ^ 48) > 32 && a9wpCYS.HFMOOd6dn(pthzbn5d4)) || (i12 & 48) == 32);
                        Object NypfFTf2 = a9wpCYS.NypfFTf();
                        if (Ads_z4 || NypfFTf2 == obj) {
                            NypfFTf2 = new ZYuSE2(new PoseTrack_aKkBB3WU(syfyw, 1, pthzbn5d4));
                            a9wpCYS.IlzY9q(NypfFTf2);
                        }
                        int i13 = i7 >> 3;
                        dM6j60 dm6j604 = dm6j603;
                        boolean z5 = z3;
                        EffectDef_merbN6e.ADIKda(xxxbs82, sjr6o03, (ZYuSE2) NypfFTf2, avma1e, dm6j604, z5, f6rOkeW2, satmbpofb, pthzbn5d4, dlg4i, a9wpCYS, (i13 & Token.DOT) | (i13 & 14) | 196608 | (i7 & 7168) | 817913856, ((i7 >> 18) & 14) | ((i6 << 3) & Token.DOT));
                        vipWXoCM2 = f6rOkeW2;
                        z2 = z5;
                        dm6j602 = dm6j604;
                        pthzbn5d3 = pthzbn5d4;
                    } else {
                        a9wpCYS.VIhQS3();
                        z2 = Ads_z;
                        vipWXoCM2 = vipWXoCM;
                        pthzbn5d3 = pthzbn5d2;
                        sjr6o03 = sjr6o02;
                        dm6j602 = dm6j60;
                    }
                    v1apS = a9wpCYS.v1apS();
                    if (v1apS != null) {
                        v1apS.ul9uLJUM = new wwykPiQ(syfyw, xxxbs8, sjr6o03, avma1e, satmbpofb, pthzbn5d3, dm6j602, z2, vipWXoCM2, dlg4i, i, i2);
                        return;
                    }
                    return;
                }
                pthzbn5d2 = pthzbn5d;
                i5 = i10 | 373293056;
                if (a9wpCYS.ADIKda(dlg4i)) {
                }
                if (a9wpCYS.EdgpIq(i5 & 1, (306783379 & i5) == 306783378 || (i6 & 3) != 2)) {
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                }
            }
        } else {
            sjr6o02 = sjr6o0;
        }
        i3 = Token.CATCH;
        int i92 = Ads_i8 | i3;
        if ((i & 3072) == 0) {
        }
        int i102 = i92 | 24576;
        i4 = i2 & 64;
        if (i4 == 0) {
        }
        pthzbn5d2 = pthzbn5d;
        i5 = i102 | 373293056;
        if (a9wpCYS.ADIKda(dlg4i)) {
        }
        if (a9wpCYS.EdgpIq(i5 & 1, (306783379 & i5) == 306783378 || (i6 & 3) != 2)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
        }
    }

    public static x2H0KUDb1 ABtCvv(List list) {
        list.getClass();
        int size = list.size();
        if (size <= 0) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        H2ruV h2ruV = ((bLo1z0) list.get(0)).f6rOkeW;
        float f = h2ruV.f6rOkeW;
        float f2 = h2ruV.whjgU;
        float f3 = h2ruV.ezDzCv6;
        float f4 = f2;
        float f5 = f4;
        float f6 = f;
        float UI_f7 = f6;
        float f8 = f3;
        for (int i = 1; i < size; i++) {
            H2ruV h2ruV2 = ((bLo1z0) list.get(i)).f6rOkeW;
            float Ads_f9 = h2ruV2.f6rOkeW;
            float f10 = h2ruV2.ezDzCv6;
            float f11 = h2ruV2.whjgU;
            f6 = Math.min(f6, Ads_f9);
            f4 = Math.min(f4, f11);
            f3 = Math.min(f3, f10);
            UI_f7 = Math.max(UI_f7, h2ruV2.f6rOkeW);
            f5 = Math.max(f5, f11);
            f8 = Math.max(f8, f10);
        }
        return new x2H0KUDb1(new H2ruV(f6, f4, f3), new H2ruV(UI_f7, f5, f8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v22, types: [iSrlW8ZYG] */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r19v2, types: [dLG4I] */
    /* JADX WARN: Type inference failed for: r45v0, types: [PoseTrack_A9wpCYS] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v29, types: [java.lang.Object] */
    public static final void ADIKda(final xxxBs8 xxxbs8, final Zmx3Uz2p zmx3Uz2p, final dLG4I dlg4i, final boolean Ads_z, final Map map, final k9aSAXlAz k9asaxlaz, final int i, final boolean z2, final int i2, final int i3, final Cx6aSDZpW cx6aSDZpW, final dLG4I dlg4i2, final kfyfeIs kfyfeis, PoseTrack_A9wpCYS a9wpCYS, final int i4, final int i5) {
        PoseTrack_Q0Ig1 q0Ig1;
        Object obj;
        b70gUx b70gux;
        int i6;
        OeH2scV0n oeH2scV0n;
        DataModel_yluye yluyeVar;
        bcOBOeMNL bcoboemnl;
        bcOBOeMNL bcoboemnl2;
        Object obj2;
        Object khcldsln;
        boolean z3;
        boolean Ads_z4;
        Object obj3;
        ?? r0;
        a9wpCYS.tGbU5au(-2118572703);
        int i7 = (i4 & 6) == 0 ? (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i4 : i4;
        if ((i4 & 48) == 0) {
            i7 |= a9wpCYS.HFMOOd6dn(zmx3Uz2p) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i7 |= a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH;
        }
        if ((i4 & 3072) == 0) {
            i7 |= a9wpCYS.pCMOplmOO(Ads_z) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i7 |= a9wpCYS.ADIKda(map) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i7 |= a9wpCYS.HFMOOd6dn(k9asaxlaz) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((i4 & 1572864) == 0) {
            i7 |= a9wpCYS.l844Z(i) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i7 |= a9wpCYS.pCMOplmOO(z2) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i7 |= a9wpCYS.l844Z(i2) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i7 |= a9wpCYS.l844Z(i3) ? 536870912 : 268435456;
        }
        int Ads_i8 = (i5 & 6) == 0 ? i5 | (a9wpCYS.ADIKda(cx6aSDZpW) ? 4 : 2) : i5;
        if ((i5 & 48) == 0) {
            Ads_i8 |= a9wpCYS.ADIKda(null) ? 32 : 16;
        }
        int UI_i9 = i7;
        if ((i5 & 384) == 0) {
            Ads_i8 |= a9wpCYS.ADIKda(null) ? 256 : Token.CATCH;
        }
        if ((i5 & 3072) == 0) {
            Ads_i8 |= a9wpCYS.ADIKda(dlg4i2) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            Ads_i8 |= (32768 & i5) == 0 ? a9wpCYS.HFMOOd6dn(kfyfeis) : a9wpCYS.ADIKda(kfyfeis) ? 16384 : 8192;
        }
        int i10 = Ads_i8;
        if (a9wpCYS.EdgpIq(UI_i9 & 1, ((UI_i9 & 306783379) == 306783378 && (i10 & 9363) == 9362) ? false : true)) {
            boolean UgSSdblux2 = EffectDef_b7ZaW2Sr.UgSSdblux(zmx3Uz2p);
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (UgSSdblux2) {
                a9wpCYS.rinpGNjq6(145661411);
                boolean z5 = (UI_i9 & Token.DOT) == 32;
                ?? NypfFTf = a9wpCYS.NypfFTf();
                PoseTrack_Q0Ig1 q0Ig12 = NypfFTf;
                if (z5 || NypfFTf == ss1Var) {
                    PoseTrack_Q0Ig1 q0Ig13 = new PoseTrack_Q0Ig1(zmx3Uz2p);
                    a9wpCYS.IlzY9q(q0Ig13);
                    q0Ig12 = q0Ig13;
                }
                q0Ig1 = q0Ig12;
                a9wpCYS.VqSO4Lt(false);
            } else {
                a9wpCYS.rinpGNjq6(145727068);
                a9wpCYS.VqSO4Lt(false);
                q0Ig1 = null;
            }
            if (EffectDef_b7ZaW2Sr.UgSSdblux(zmx3Uz2p)) {
                a9wpCYS.rinpGNjq6(145925283);
                boolean HFMOOd6dn2 = ((UI_i9 & Token.DOT) == 32) | a9wpCYS.HFMOOd6dn(q0Ig1);
                ?? NypfFTf2 = a9wpCYS.NypfFTf();
                b70gUx b70gux2 = NypfFTf2;
                if (HFMOOd6dn2 || NypfFTf2 == ss1Var) {
                    b70gUx b70gux3 = new b70gUx(q0Ig1, 6, zmx3Uz2p);
                    a9wpCYS.IlzY9q(b70gux3);
                    b70gux2 = b70gux3;
                }
                b70gux = b70gux2;
                a9wpCYS.VqSO4Lt(false);
            } else {
                a9wpCYS.rinpGNjq6(146022561);
                boolean z6 = (UI_i9 & Token.DOT) == 32;
                Object NypfFTf3 = a9wpCYS.NypfFTf();
                if (z6 || NypfFTf3 == ss1Var) {
                    GLRender_Bf9bOH bf9bOH = new GLRender_Bf9bOH(3, zmx3Uz2p);
                    a9wpCYS.IlzY9q(bf9bOH);
                    obj = bf9bOH;
                } else {
                    obj = NypfFTf3;
                }
                b70gux = (OeH2scV0n) obj;
                a9wpCYS.VqSO4Lt(false);
            }
            if (Ads_z) {
                if (map != null) {
                    DataModel_yluye yluyeVar2 = duQ2EQ.f6rOkeW;
                    if (!map.isEmpty()) {
                        int length = zmx3Uz2p.AAWjF6fH.length();
                        List list = zmx3Uz2p.ADIKda;
                        if (list != null) {
                            i6 = i10;
                            r0 = new ArrayList(list.size());
                            int size = list.size();
                            oeH2scV0n = b70gux;
                            int i11 = 0;
                            while (i11 < size) {
                                List list2 = list;
                                EMVySC3 eMVySC3 = (EMVySC3) list.get(i11);
                                int i12 = size;
                                Object obj4 = eMVySC3.f6rOkeW;
                                int i13 = i11;
                                int i14 = eMVySC3.ezDzCv6;
                                int i15 = eMVySC3.whjgU;
                                String str = eMVySC3.ul9uLJUM;
                                if ((obj4 instanceof QVMfqpGX2) && "androidx.compose.foundation.text.inlineContent".equals(str) && xzP9E.whjgU(0, length, i15, i14)) {
                                    Object obj5 = eMVySC3.f6rOkeW;
                                    obj5.getClass();
                                    r0.add(new EMVySC3(i15, str, ((QVMfqpGX2) obj5).f6rOkeW, i14));
                                }
                                i11 = i13 + 1;
                                size = i12;
                                list = list2;
                            }
                        } else {
                            i6 = i10;
                            oeH2scV0n = b70gux;
                            r0 = iSrlW8ZYG.ADIKda;
                        }
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = r0.size();
                        for (int i16 = 0; i16 < size2; i16++) {
                            if (map.get(((EMVySC3) r0.get(i16)).f6rOkeW) != null) {
                                Analytics_hLre3N.K9OlLG();
                                return;
                            }
                        }
                        yluyeVar = new DataModel_yluye(arrayList, arrayList2);
                        bcoboemnl = null;
                    }
                }
                i6 = i10;
                oeH2scV0n = b70gux;
                yluyeVar = duQ2EQ.f6rOkeW;
                bcoboemnl = null;
            } else {
                i6 = i10;
                oeH2scV0n = b70gux;
                bcoboemnl = null;
                yluyeVar = new DataModel_yluye(null, null);
            }
            List list3 = (List) yluyeVar.ADIKda;
            List list4 = (List) yluyeVar.AAWjF6fH;
            if (Ads_z) {
                a9wpCYS.rinpGNjq6(146338668);
                ?? NypfFTf4 = a9wpCYS.NypfFTf();
                DataModel_V5wTnZ v5wTnZ = NypfFTf4;
                if (NypfFTf4 == ss1Var) {
                    DataModel_V5wTnZ Nz1TwXGk = EffectDef_lpDEzQ097.Nz1TwXGk(bcoboemnl);
                    a9wpCYS.IlzY9q(Nz1TwXGk);
                    v5wTnZ = Nz1TwXGk;
                }
                a9wpCYS.VqSO4Lt(false);
                bcoboemnl2 = v5wTnZ;
            } else {
                a9wpCYS.rinpGNjq6(146426428);
                a9wpCYS.VqSO4Lt(false);
                bcoboemnl2 = bcoboemnl;
            }
            if (Ads_z) {
                a9wpCYS.rinpGNjq6(146519677);
                boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(bcoboemnl2);
                Object NypfFTf5 = a9wpCYS.NypfFTf();
                Object obj6 = NypfFTf5;
                if (HFMOOd6dn3 || NypfFTf5 == ss1Var) {
                    QIjc9iU qIjc9iU = new QIjc9iU(bcoboemnl2, 5);
                    a9wpCYS.IlzY9q(qIjc9iU);
                    obj6 = qIjc9iU;
                }
                a9wpCYS.VqSO4Lt(false);
                obj2 = (dLG4I) obj6;
            } else {
                a9wpCYS.rinpGNjq6(146591100);
                a9wpCYS.VqSO4Lt(false);
                obj2 = bcoboemnl;
            }
            int i17 = (UI_i9 >> 3) & 14;
            int i18 = 3;
            Wj3s2K.f6rOkeW(zmx3Uz2p, k9asaxlaz, cx6aSDZpW, list3, a9wpCYS, ((i6 << 6) & 896) | ((UI_i9 >> 12) & Token.DOT) | i17);
            Zmx3Uz2p zmx3Uz2p2 = (Zmx3Uz2p) oeH2scV0n.f6rOkeW();
            boolean ADIKda2 = a9wpCYS.ADIKda(q0Ig1) | ((UI_i9 & 896) == 256);
            Object NypfFTf6 = a9wpCYS.NypfFTf();
            Object obj7 = NypfFTf6;
            if (ADIKda2 || NypfFTf6 == ss1Var) {
                pZvcBihO pzvcbiho = new pZvcBihO(q0Ig1, dlg4i, 0);
                a9wpCYS.IlzY9q(pzvcbiho);
                obj7 = pzvcbiho;
            }
            bcOBOeMNL bcoboemnl3 = bcoboemnl2;
            int i19 = 2;
            xxxBs8 krCyMP = krCyMP(xxxbs8, zmx3Uz2p2, k9asaxlaz, (dLG4I) obj7, i, z2, i2, i3, cx6aSDZpW, list3, obj2, dlg4i2, kfyfeis);
            if (Ads_z) {
                a9wpCYS.rinpGNjq6(147947537);
                boolean ADIKda3 = a9wpCYS.ADIKda(q0Ig1);
                Object NypfFTf7 = a9wpCYS.NypfFTf();
                Object obj8 = NypfFTf7;
                if (ADIKda3 || NypfFTf7 == ss1Var) {
                    wDrnvze wdrnvze = new wDrnvze(q0Ig1, 1);
                    a9wpCYS.IlzY9q(wdrnvze);
                    obj8 = wdrnvze;
                }
                OeH2scV0n oeH2scV0n2 = (OeH2scV0n) obj8;
                boolean HFMOOd6dn4 = a9wpCYS.HFMOOd6dn(bcoboemnl3);
                Object NypfFTf8 = a9wpCYS.NypfFTf();
                Object obj9 = NypfFTf8;
                if (HFMOOd6dn4 || NypfFTf8 == ss1Var) {
                    br8pDS br8pds = new br8pDS(bcoboemnl3, i18);
                    a9wpCYS.IlzY9q(br8pds);
                    obj9 = br8pds;
                }
                khcldsln = new khcldSlN(oeH2scV0n2, 1, (OeH2scV0n) obj9);
                a9wpCYS.VqSO4Lt(false);
            } else {
                a9wpCYS.rinpGNjq6(147770775);
                boolean ADIKda4 = a9wpCYS.ADIKda(q0Ig1);
                Object NypfFTf9 = a9wpCYS.NypfFTf();
                if (ADIKda4 || NypfFTf9 == ss1Var) {
                    Ads_z4 = false;
                    wDrnvze wdrnvze2 = new wDrnvze(q0Ig1, false ? 1 : 0);
                    a9wpCYS.IlzY9q(wdrnvze2);
                    obj3 = wdrnvze2;
                } else {
                    Ads_z4 = false;
                    obj3 = NypfFTf9;
                }
                khcldsln = new PoseTrack_q5b6sw(i19, (OeH2scV0n) obj3);
                a9wpCYS.VqSO4Lt(Ads_z4);
            }
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, krCyMP);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, khcldsln);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            if (q0Ig1 == null) {
                a9wpCYS.rinpGNjq6(-433557001);
                z3 = false;
            } else {
                z3 = false;
                a9wpCYS.rinpGNjq6(-291080374);
                q0Ig1.f6rOkeW(0, a9wpCYS);
            }
            a9wpCYS.VqSO4Lt(z3);
            if (list4 == null) {
                a9wpCYS.rinpGNjq6(-433506223);
            } else {
                a9wpCYS.rinpGNjq6(-433506222);
                duQ2EQ.f6rOkeW(zmx3Uz2p, list4, a9wpCYS, i17);
            }
            a9wpCYS.VqSO4Lt(z3);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: RrML38PO5
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj10, Object obj11) {
                    ((Integer) obj11).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i4 | 1);
                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i5);
                    EffectDef_IbZHUkiv.ADIKda(xxxBs8.this, zmx3Uz2p, dlg4i, Ads_z, map, k9asaxlaz, i, z2, i2, i3, cx6aSDZpW, dlg4i2, kfyfeis, (PoseTrack_A9wpCYS) obj10, YjE2wtb2, YjE2wtb22);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static Uyu850x6 CaRhJh1(String str, int i, m9fuUr m9fuur, float f, float f2, float[] fArr, boolean Ads_z) {
        str.getClass();
        m9fuur.getClass();
        float f3 = m9fuur.ezDzCv6;
        float f4 = m9fuur.ul9uLJUM;
        float[] rinpGNjq6 = rinpGNjq6(m9fuur, (-f3) * f, (-f4) * f2);
        return new Uyu850x6(str, i, new float[]{m9fuur.f6rOkeW + f + rinpGNjq6[0], m9fuur.whjgU + f2 + rinpGNjq6[1], (-m9fuur.ADIKda) + rinpGNjq6[2]}, rinpGNjq6(m9fuur, f3, TimelineKeyframeEngine.ezDzCv6), rinpGNjq6(m9fuur, TimelineKeyframeEngine.ezDzCv6, f4), fArr, Ads_z);
    }

    public static final int DeqBrqJkz(k7lr2I k7lr2i, long j, KDFtU kDFtU) {
        float HFMOOd6dn2 = kDFtU != null ? kDFtU.HFMOOd6dn() : TimelineKeyframeEngine.ezDzCv6;
        int i = (int) (4294967295L & j);
        int l844Z2 = k7lr2i.l844Z(Float.intBitsToFloat(i));
        if (Float.intBitsToFloat(i) < k7lr2i.UgSSdblux(l844Z2) - HFMOOd6dn2 || Float.intBitsToFloat(i) > k7lr2i.whjgU(l844Z2) + HFMOOd6dn2) {
            return -1;
        }
        int i2 = (int) (j >> 32);
        if (Float.intBitsToFloat(i2) < (-HFMOOd6dn2) || Float.intBitsToFloat(i2) > k7lr2i.ul9uLJUM + HFMOOd6dn2) {
            return -1;
        }
        return l844Z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ETXmI(final String str, final dLG4I dlg4i, xxxBs8 xxxbs8, boolean Ads_z, k9aSAXlAz k9asaxlaz, HZG6iE9 hZG6iE9, HZG6iE9 hZG6iE92, HZG6iE9 hZG6iE93, boolean z2, sQ1y4Win sq1y4win, Mh1YfN8t mh1YfN8t, XpHwyHLfo xpHwyHLfo, boolean z3, int i, int i2, QSmcwHoKz qSmcwHoKz, g1HAniyh g1haniyh, PoseTrack_A9wpCYS a9wpCYS, final int i3, final int i4, final int i5) {
        xxxBs8 xxxbs82;
        int i6;
        int i7;
        HZG6iE9 hZG6iE94;
        int Ads_i8;
        int UI_i9;
        int i10;
        HZG6iE9 hZG6iE95;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean Ads_z4;
        int i16;
        int i17;
        final boolean z5;
        final k9aSAXlAz k9asaxlaz2;
        final boolean z6;
        final sQ1y4Win sq1y4win2;
        final Mh1YfN8t mh1YfN8t2;
        final XpHwyHLfo xpHwyHLfo2;
        final int i18;
        final QSmcwHoKz qSmcwHoKz2;
        final g1HAniyh g1haniyh2;
        final HZG6iE9 hZG6iE96;
        final xxxBs8 xxxbs83;
        final HZG6iE9 hZG6iE97;
        final boolean z7;
        final HZG6iE9 hZG6iE98;
        final int i19;
        d1j8kzvbl v1apS;
        k9aSAXlAz k9asaxlaz3;
        QSmcwHoKz qSmcwHoKz3;
        HZG6iE9 hZG6iE99;
        sQ1y4Win sq1y4win3;
        int i20;
        HZG6iE9 hZG6iE910;
        int DataModel_i21;
        boolean z8;
        boolean z9;
        xxxBs8 xxxbs84;
        HZG6iE9 hZG6iE911;
        Mh1YfN8t mh1YfN8t3;
        XpHwyHLfo xpHwyHLfo3;
        g1HAniyh g1haniyh3;
        boolean z10;
        a9wpCYS.tGbU5au(1901501544);
        int i22 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i3;
        if ((i3 & 48) == 0) {
            i22 |= a9wpCYS.ADIKda(dlg4i) ? 32 : 16;
        }
        int i23 = i5 & 4;
        if (i23 != 0) {
            i22 |= 384;
        } else if ((i3 & 384) == 0) {
            xxxbs82 = xxxbs8;
            i22 |= a9wpCYS.HFMOOd6dn(xxxbs82) ? 256 : Token.CATCH;
            int i24 = 93184 | i22;
            i6 = i5 & 64;
            if (i6 == 0) {
                i24 = 1666048 | i22;
            } else if ((1572864 & i3) == 0) {
                i24 |= a9wpCYS.ADIKda(hZG6iE9) ? 1048576 : 524288;
                i7 = i5 & Token.CATCH;
                if (i7 != 0) {
                    i24 |= 12582912;
                    hZG6iE94 = hZG6iE92;
                } else {
                    hZG6iE94 = hZG6iE92;
                    if ((i3 & 12582912) == 0) {
                        i24 |= a9wpCYS.ADIKda(hZG6iE94) ? 8388608 : 4194304;
                    }
                }
                Ads_i8 = i24 | 905969664;
                int i25 = i4 | 54;
                UI_i9 = i5 & 4096;
                if (UI_i9 != 0) {
                    i10 = 524288;
                    i11 = i4 | 438;
                    hZG6iE95 = hZG6iE93;
                } else {
                    i10 = 524288;
                    if ((i4 & 384) == 0) {
                        hZG6iE95 = hZG6iE93;
                        i25 |= a9wpCYS.ADIKda(hZG6iE95) ? 256 : Token.CATCH;
                    } else {
                        hZG6iE95 = hZG6iE93;
                    }
                    i11 = i25;
                }
                i12 = i5 & 8192;
                if (i12 != 0) {
                    i14 = i11 | 3072;
                    i13 = i12;
                } else {
                    i13 = i12;
                    i14 = i11 | (a9wpCYS.pCMOplmOO(z2) ? 2048 : 1024);
                }
                int i26 = i14 | 1794048;
                i15 = i5 & 131072;
                if (i15 != 0) {
                    i26 = i14 | 14376960;
                } else if ((i4 & 12582912) == 0) {
                    Ads_z4 = z3;
                    i26 |= a9wpCYS.pCMOplmOO(Ads_z4) ? 8388608 : 4194304;
                    i16 = i26 | 33554432;
                    i17 = i5 & i10;
                    if (i17 == 0) {
                        i16 = i26 | 838860800;
                    } else if ((i4 & 805306368) == 0) {
                        i16 |= a9wpCYS.l844Z(i2) ? 536870912 : 268435456;
                    }
                    if (a9wpCYS.EdgpIq(Ads_i8 & 1, ((Ads_i8 & 306783379) != 306783378 && (i16 & 306783379) == 306783378 && ((22 | (((i5 & 4194304) == 0 || !a9wpCYS.HFMOOd6dn(g1haniyh)) ? (char) 128 : (char) 256)) & Token.DOTDOT) == 146) ? false : true)) {
                        a9wpCYS.VIhQS3();
                        z5 = Ads_z;
                        k9asaxlaz2 = k9asaxlaz;
                        z6 = z2;
                        sq1y4win2 = sq1y4win;
                        mh1YfN8t2 = mh1YfN8t;
                        xpHwyHLfo2 = xpHwyHLfo;
                        i18 = i;
                        qSmcwHoKz2 = qSmcwHoKz;
                        g1haniyh2 = g1haniyh;
                        hZG6iE96 = hZG6iE94;
                        xxxbs83 = xxxbs82;
                        hZG6iE97 = hZG6iE95;
                        z7 = Ads_z4;
                        hZG6iE98 = hZG6iE9;
                        i19 = i2;
                    } else {
                        a9wpCYS.nRQYckxJL();
                        if ((i3 & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                            xxxBs8 xxxbs85 = i23 != 0 ? Ag92vGOx1.f6rOkeW : xxxbs82;
                            k9asaxlaz3 = (k9aSAXlAz) a9wpCYS.QVd7WzeM(PoseTrack_SOH0xex.f6rOkeW);
                            HZG6iE9 hZG6iE912 = i6 != 0 ? null : hZG6iE9;
                            if (i7 != 0) {
                                hZG6iE94 = null;
                            }
                            if (UI_i9 != 0) {
                                hZG6iE95 = null;
                            }
                            boolean z11 = i13 != 0 ? false : z2;
                            Analytics_BvM6dqV bvM6dqV = Graphics_k91.efpUr;
                            Mh1YfN8t mh1YfN8t4 = Mh1YfN8t.l844Z;
                            XpHwyHLfo xpHwyHLfo4 = XpHwyHLfo.ezDzCv6;
                            if (i15 != 0) {
                                Ads_z4 = false;
                            }
                            int i27 = Ads_z4 ? 1 : Integer.MAX_VALUE;
                            int i28 = i17 != 0 ? 1 : i2;
                            QSmcwHoKz f6rOkeW2 = dFlWMLlNw.f6rOkeW(Timeline_lEaEuxc.l844Z, a9wpCYS);
                            xxxBs8 xxxbs86 = xxxbs85;
                            if ((i5 & 4194304) != 0) {
                                qSmcwHoKz3 = f6rOkeW2;
                                hZG6iE99 = hZG6iE94;
                                sq1y4win3 = bvM6dqV;
                                hZG6iE910 = hZG6iE95;
                                DataModel_i21 = i28;
                                z8 = Ads_z4;
                                xxxbs84 = xxxbs86;
                                hZG6iE911 = hZG6iE912;
                                mh1YfN8t3 = mh1YfN8t4;
                                xpHwyHLfo3 = xpHwyHLfo4;
                                g1haniyh3 = DepthMeshTextureRenderer.qLct9R1Ik(6, a9wpCYS);
                                z10 = z11;
                                i20 = i27;
                                z9 = true;
                            } else {
                                qSmcwHoKz3 = f6rOkeW2;
                                hZG6iE99 = hZG6iE94;
                                sq1y4win3 = bvM6dqV;
                                i20 = i27;
                                hZG6iE910 = hZG6iE95;
                                DataModel_i21 = i28;
                                z8 = Ads_z4;
                                z9 = true;
                                xxxbs84 = xxxbs86;
                                hZG6iE911 = hZG6iE912;
                                mh1YfN8t3 = mh1YfN8t4;
                                xpHwyHLfo3 = xpHwyHLfo4;
                                g1haniyh3 = g1haniyh;
                                z10 = z11;
                            }
                        } else {
                            a9wpCYS.VIhQS3();
                            z9 = Ads_z;
                            k9asaxlaz3 = k9asaxlaz;
                            hZG6iE911 = hZG6iE9;
                            sq1y4win3 = sq1y4win;
                            mh1YfN8t3 = mh1YfN8t;
                            i20 = i;
                            DataModel_i21 = i2;
                            qSmcwHoKz3 = qSmcwHoKz;
                            g1haniyh3 = g1haniyh;
                            hZG6iE99 = hZG6iE94;
                            xxxbs84 = xxxbs82;
                            hZG6iE910 = hZG6iE95;
                            z8 = Ads_z4;
                            z10 = z2;
                            xpHwyHLfo3 = xpHwyHLfo;
                        }
                        a9wpCYS.qLct9R1Ik();
                        a9wpCYS.rinpGNjq6(1310051731);
                        Object NypfFTf = a9wpCYS.NypfFTf();
                        if (NypfFTf == FIgRr.f6rOkeW) {
                            NypfFTf = H6OWkXZ5h.ETXmI(a9wpCYS);
                        }
                        fz3a4 fz3a4Var = (fz3a4) NypfFTf;
                        boolean z12 = false;
                        a9wpCYS.VqSO4Lt(false);
                        a9wpCYS.rinpGNjq6(1981927842);
                        long ezDzCv62 = k9asaxlaz3.ezDzCv6();
                        if (ezDzCv62 == 16) {
                            ezDzCv62 = !z9 ? g1haniyh3.ezDzCv6 : z10 ? g1haniyh3.ul9uLJUM : ((Boolean) EffectDef_merbN6e.LjzdkTaiR(fz3a4Var, a9wpCYS, 0).getValue()).booleanValue() ? g1haniyh3.f6rOkeW : g1haniyh3.whjgU;
                            z12 = false;
                        }
                        long j = ezDzCv62;
                        a9wpCYS.VqSO4Lt(z12);
                        int i29 = i20;
                        EffectDef_gFtJR2g0.ezDzCv6(pThg53.f6rOkeW.f6rOkeW(g1haniyh3.QVd7WzeM), EffectDef_ahYTF0COw.ABtCvv(1874034984, new PoseTrack_cA85T7IC3(xxxbs84, hZG6iE911, z10, g1haniyh3, str, dlg4i, z9, k9asaxlaz3.l844Z(new k9aSAXlAz(j, 0L, null, null, null, null, 0L, 0, 0L, null, 16777214)), mh1YfN8t3, xpHwyHLfo3, z8, i29, DataModel_i21, sq1y4win3, fz3a4Var, hZG6iE99, hZG6iE910, qSmcwHoKz3), a9wpCYS), a9wpCYS, 56);
                        k9asaxlaz2 = k9asaxlaz3;
                        xxxbs83 = xxxbs84;
                        hZG6iE98 = hZG6iE911;
                        z5 = z9;
                        mh1YfN8t2 = mh1YfN8t3;
                        xpHwyHLfo2 = xpHwyHLfo3;
                        z7 = z8;
                        i18 = i29;
                        i19 = DataModel_i21;
                        sq1y4win2 = sq1y4win3;
                        hZG6iE96 = hZG6iE99;
                        qSmcwHoKz2 = qSmcwHoKz3;
                        g1haniyh2 = g1haniyh3;
                        z6 = z10;
                        hZG6iE97 = hZG6iE910;
                    }
                    v1apS = a9wpCYS.v1apS();
                    if (v1apS == null) {
                        v1apS.ul9uLJUM = new HZG6iE9() { // from class: O74qr7E
                            @Override // defpackage.HZG6iE9
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i3 | 1);
                                int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i4);
                                EffectDef_IbZHUkiv.ETXmI(str, dlg4i, xxxbs83, z5, k9asaxlaz2, hZG6iE98, hZG6iE96, hZG6iE97, z6, sq1y4win2, mh1YfN8t2, xpHwyHLfo2, z7, i18, i19, qSmcwHoKz2, g1haniyh2, (PoseTrack_A9wpCYS) obj, YjE2wtb2, YjE2wtb22, i5);
                                return RHta768t.f6rOkeW;
                            }
                        };
                        return;
                    }
                    return;
                }
                Ads_z4 = z3;
                i16 = i26 | 33554432;
                i17 = i5 & i10;
                if (i17 == 0) {
                }
                if (a9wpCYS.EdgpIq(Ads_i8 & 1, ((Ads_i8 & 306783379) != 306783378 && (i16 & 306783379) == 306783378 && ((22 | (((i5 & 4194304) == 0 || !a9wpCYS.HFMOOd6dn(g1haniyh)) ? (char) 128 : (char) 256)) & Token.DOTDOT) == 146) ? false : true)) {
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS == null) {
                }
            }
            i7 = i5 & Token.CATCH;
            if (i7 != 0) {
            }
            Ads_i8 = i24 | 905969664;
            int i252 = i4 | 54;
            UI_i9 = i5 & 4096;
            if (UI_i9 != 0) {
            }
            i12 = i5 & 8192;
            if (i12 != 0) {
            }
            int i262 = i14 | 1794048;
            i15 = i5 & 131072;
            if (i15 != 0) {
            }
            Ads_z4 = z3;
            i16 = i262 | 33554432;
            i17 = i5 & i10;
            if (i17 == 0) {
            }
            if (a9wpCYS.EdgpIq(Ads_i8 & 1, ((Ads_i8 & 306783379) != 306783378 && (i16 & 306783379) == 306783378 && ((22 | (((i5 & 4194304) == 0 || !a9wpCYS.HFMOOd6dn(g1haniyh)) ? (char) 128 : (char) 256)) & Token.DOTDOT) == 146) ? false : true)) {
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
            }
        }
        xxxbs82 = xxxbs8;
        int i242 = 93184 | i22;
        i6 = i5 & 64;
        if (i6 == 0) {
        }
        i7 = i5 & Token.CATCH;
        if (i7 != 0) {
        }
        Ads_i8 = i242 | 905969664;
        int i2522 = i4 | 54;
        UI_i9 = i5 & 4096;
        if (UI_i9 != 0) {
        }
        i12 = i5 & 8192;
        if (i12 != 0) {
        }
        int i2622 = i14 | 1794048;
        i15 = i5 & 131072;
        if (i15 != 0) {
        }
        Ads_z4 = z3;
        i16 = i2622 | 33554432;
        i17 = i5 & i10;
        if (i17 == 0) {
        }
        if (a9wpCYS.EdgpIq(Ads_i8 & 1, ((Ads_i8 & 306783379) != 306783378 && (i16 & 306783379) == 306783378 && ((22 | (((i5 & 4194304) == 0 || !a9wpCYS.HFMOOd6dn(g1haniyh)) ? (char) 128 : (char) 256)) & Token.DOTDOT) == 146) ? false : true)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    public static x2H0KUDb1 EdgpIq(ArrayList arrayList) {
        int size = arrayList.size();
        if (size <= 0) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        H2ruV h2ruV = (H2ruV) arrayList.get(0);
        float f = h2ruV.f6rOkeW;
        float f2 = h2ruV.whjgU;
        float f3 = h2ruV.ezDzCv6;
        float f4 = f2;
        float f5 = f4;
        float f6 = f;
        float UI_f7 = f6;
        float f8 = f3;
        for (int i = 1; i < size; i++) {
            H2ruV h2ruV2 = (H2ruV) arrayList.get(i);
            float Ads_f9 = h2ruV2.f6rOkeW;
            float f10 = h2ruV2.ezDzCv6;
            float f11 = h2ruV2.whjgU;
            f6 = Math.min(f6, Ads_f9);
            f4 = Math.min(f4, f11);
            f3 = Math.min(f3, f10);
            UI_f7 = Math.max(UI_f7, h2ruV2.f6rOkeW);
            f5 = Math.max(f5, f11);
            f8 = Math.max(f8, f10);
        }
        return new x2H0KUDb1(new H2ruV(f6, f4, f3), new H2ruV(UI_f7, f5, f8));
    }

    public static final void HFMOOd6dn(HyAptSK hyAptSK, List list, List list2, Object obj, dLG4I dlg4i, long j, long j2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        dLG4I dlg4i2;
        boolean Ads_z;
        boolean z2;
        LinkedHashMap linkedHashMap;
        boolean z3;
        LinkedHashMap linkedHashMap2;
        boolean Ads_z4;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        hyAptSK.getClass();
        String str = hyAptSK.f6rOkeW;
        list.getClass();
        list2.getClass();
        dlg4i.getClass();
        a9wpCYS2.tGbU5au(-1815980548);
        int i2 = (i & 6) == 0 ? (a9wpCYS2.ADIKda(hyAptSK) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= a9wpCYS2.ADIKda(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS2.ADIKda(list2) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS2.ADIKda(obj) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            dlg4i2 = dlg4i;
            i2 |= a9wpCYS2.ADIKda(dlg4i2) ? 16384 : 8192;
        } else {
            dlg4i2 = dlg4i;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS2.UgSSdblux(j) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((1572864 & i) == 0) {
            i2 |= a9wpCYS2.UgSSdblux(j2) ? 1048576 : 524288;
        }
        int i3 = i2;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 599187) != 599186)) {
            ObpsH obpsH = GiqeV7.f6rOkeW;
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            List<uPO8W> list3 = obpsH.ul9uLJUM;
            int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list3, 10));
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(ABtCvv >= 16 ? ABtCvv : 16);
            for (uPO8W upo8w : list3) {
                String str2 = upo8w.f6rOkeW;
                StringBuilder VqSO4Lt = v9PYFr2V.VqSO4Lt(str, str2, "fx:", str, ":");
                VqSO4Lt.append(str2);
                linkedHashMap3.put(VqSO4Lt.toString(), upo8w.pCMOplmOO);
            }
            boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(str);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            Object obj2 = FIgRr.f6rOkeW;
            if (HFMOOd6dn2 || NypfFTf == obj2) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            boolean HFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(str);
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf2 == obj2) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf2;
            boolean HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(str);
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn4 || NypfFTf3 == obj2) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS2.IlzY9q(NypfFTf3);
            }
            bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) NypfFTf3;
            boolean HFMOOd6dn5 = a9wpCYS2.HFMOOd6dn(str);
            Object NypfFTf4 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn5 || NypfFTf4 == obj2) {
                NypfFTf4 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.TRUE);
                a9wpCYS2.IlzY9q(NypfFTf4);
            }
            bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) NypfFTf4;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            xCKivj xckivj = new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0));
            NcUaWNd ncUaWNd = DepthMeshTextureRenderer.LjzdkTaiR;
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(xckivj, ncUaWNd, a9wpCYS2, 6);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            bcOBOeMNL bcoboemnl5 = bcoboemnl;
            pCMOplmOO(list, obj, dlg4i2, j, j2, linkedHashMap3, null, a9wpCYS2);
            String hI510bb = clntcv2m.hI510bb("Enable");
            boolean booleanValue = ((Boolean) bcoboemnl4.getValue()).booleanValue();
            boolean HFMOOd6dn6 = a9wpCYS2.HFMOOd6dn(bcoboemnl4);
            Object NypfFTf5 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn6 || NypfFTf5 == obj2) {
                NypfFTf5 = new UeIFbT8(bcoboemnl4, 1);
                a9wpCYS2.IlzY9q(NypfFTf5);
            }
            UgSSdblux(0, a9wpCYS2, (OeH2scV0n) NypfFTf5, hI510bb, booleanValue);
            if (((Boolean) bcoboemnl4.getValue()).booleanValue()) {
                a9wpCYS2.rinpGNjq6(-1370094016);
                Ads_z = false;
                pCMOplmOO(list, obj, dlg4i, j, j2, linkedHashMap3, "Enable", a9wpCYS2);
            } else {
                Ads_z = false;
                a9wpCYS2.rinpGNjq6(474651024);
            }
            a9wpCYS2.VqSO4Lt(Ads_z);
            String hI510bb2 = clntcv2m.hI510bb("Behaviour");
            boolean booleanValue2 = ((Boolean) bcoboemnl3.getValue()).booleanValue();
            boolean HFMOOd6dn7 = a9wpCYS2.HFMOOd6dn(bcoboemnl3);
            Object NypfFTf6 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn7 || NypfFTf6 == obj2) {
                NypfFTf6 = new UeIFbT8(bcoboemnl3, 2);
                a9wpCYS2.IlzY9q(NypfFTf6);
            }
            UgSSdblux(0, a9wpCYS2, (OeH2scV0n) NypfFTf6, hI510bb2, booleanValue2);
            if (((Boolean) bcoboemnl3.getValue()).booleanValue()) {
                a9wpCYS2.rinpGNjq6(-1370089437);
                z2 = false;
                pCMOplmOO(list, obj, dlg4i, j, j2, linkedHashMap3, "Behaviour", a9wpCYS2);
                linkedHashMap = linkedHashMap3;
            } else {
                z2 = false;
                linkedHashMap = linkedHashMap3;
                a9wpCYS2.rinpGNjq6(474651024);
            }
            a9wpCYS2.VqSO4Lt(z2);
            String hI510bb3 = clntcv2m.hI510bb("Operator Controls");
            boolean booleanValue3 = ((Boolean) bcoboemnl2.getValue()).booleanValue();
            boolean HFMOOd6dn8 = a9wpCYS2.HFMOOd6dn(bcoboemnl2);
            Object NypfFTf7 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn8 || NypfFTf7 == obj2) {
                NypfFTf7 = new UeIFbT8(bcoboemnl2, 3);
                a9wpCYS2.IlzY9q(NypfFTf7);
            }
            UgSSdblux(0, a9wpCYS2, (OeH2scV0n) NypfFTf7, hI510bb3, booleanValue3);
            if (((Boolean) bcoboemnl2.getValue()).booleanValue()) {
                a9wpCYS2.rinpGNjq6(-1370083942);
                xxxBs8 qLct9R1Ik = MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx1, 12.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 14);
                uTZMx f6rOkeW3 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, ncUaWNd, a9wpCYS2, 0);
                int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik);
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW3);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
                a9wpCYS2.rinpGNjq6(-1992129809);
                for (String str3 : rU4Rk7QB.f6rOkeW) {
                    boolean efpUr = EffectDef_kpF3wsvz.efpUr((String) bcoboemnl5.getValue(), str3);
                    String hI510bb4 = clntcv2m.hI510bb(str3);
                    bcOBOeMNL bcoboemnl6 = bcoboemnl5;
                    boolean HFMOOd6dn9 = a9wpCYS2.HFMOOd6dn(bcoboemnl6) | a9wpCYS2.pCMOplmOO(efpUr) | a9wpCYS2.HFMOOd6dn(str3);
                    Object NypfFTf8 = a9wpCYS2.NypfFTf();
                    if (HFMOOd6dn9 || NypfFTf8 == obj2) {
                        NypfFTf8 = new fX3Ili2pK(efpUr, str3, bcoboemnl6, 1);
                        a9wpCYS2.IlzY9q(NypfFTf8);
                    }
                    UgSSdblux(0, a9wpCYS2, (OeH2scV0n) NypfFTf8, hI510bb4, efpUr);
                    if (efpUr) {
                        a9wpCYS2.rinpGNjq6(1286432317);
                        a9wpCYS2.rinpGNjq6(457143453);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : list2) {
                            xVEesW2p7 xveesw2p7 = (xVEesW2p7) obj3;
                            if (str3.equals("Blur") ? EffectDef_kpF3wsvz.efpUr(xveesw2p7.f6rOkeW, "Blur Tint") : str3.equals("Color") && EffectDef_kpF3wsvz.efpUr(xveesw2p7.f6rOkeW, "Colorize")) {
                                arrayList.add(obj3);
                            }
                        }
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS2;
                            EffectDef_lr.whjgU((xVEesW2p7) arrayList.get(i4), obj, dlg4i, j, j2, a9wpCYS3, (i3 >> 6) & 65520);
                            size = size;
                            i4++;
                            a9wpCYS2 = a9wpCYS3;
                        }
                        a9wpCYS2.VqSO4Lt(false);
                        Ads_z4 = false;
                        linkedHashMap2 = linkedHashMap;
                        pCMOplmOO(list, obj, dlg4i, j, j2, linkedHashMap2, str3, a9wpCYS2);
                    } else {
                        linkedHashMap2 = linkedHashMap;
                        Ads_z4 = false;
                        a9wpCYS2.rinpGNjq6(1283746167);
                    }
                    a9wpCYS2.VqSO4Lt(Ads_z4);
                    linkedHashMap = linkedHashMap2;
                    bcoboemnl5 = bcoboemnl6;
                }
                z3 = true;
                x81uH1X.qLct9R1Ik(a9wpCYS2, false, true, false);
            } else {
                z3 = true;
                a9wpCYS2.rinpGNjq6(474651024);
                a9wpCYS2.VqSO4Lt(false);
            }
            a9wpCYS2.VqSO4Lt(z3);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new wb98J(hyAptSK, list, list2, obj, dlg4i, j, j2, i, 1);
        }
    }

    public static final PKZt48 HyZdy() {
        PKZt48 pKZt48 = AAWjF6fH;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Exposure", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = lwH0w.HFMOOd6dn(19.0f, 3.0f, 5.0f, 3.0f);
        HFMOOd6dn2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.LyrUgTu(14.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.HFMOOd6dn(14.0f);
        HFMOOd6dn2.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.pCMOplmOO(21.0f, 5.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(6.0f, 7.0f);
        HFMOOd6dn2.HFMOOd6dn(5.0f);
        HFMOOd6dn2.LyrUgTu(1.5f);
        cJndfciT.kYyJL6z(HFMOOd6dn2, 6.0f, 8.5f, 6.0f, 7.0f);
        HFMOOd6dn2.AAWjF6fH(19.0f, 19.0f);
        HFMOOd6dn2.pCMOplmOO(5.0f, 19.0f);
        v9PYFr2V.v1apS(HFMOOd6dn2, 19.0f, 5.0f, 14.0f);
        HFMOOd6dn2.AAWjF6fH(14.5f, 16.0f);
        HFMOOd6dn2.LyrUgTu(2.0f);
        HFMOOd6dn2.pCMOplmOO(16.0f, 18.0f);
        HFMOOd6dn2.LyrUgTu(-2.0f);
        HFMOOd6dn2.HFMOOd6dn(2.0f);
        HFMOOd6dn2.LyrUgTu(-1.5f);
        HFMOOd6dn2.HFMOOd6dn(-2.0f);
        HFMOOd6dn2.LyrUgTu(-2.0f);
        HFMOOd6dn2.HFMOOd6dn(-1.5f);
        HFMOOd6dn2.LyrUgTu(2.0f);
        HFMOOd6dn2.HFMOOd6dn(-2.0f);
        HFMOOd6dn2.pCMOplmOO(12.5f, 16.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        AAWjF6fH = whjgU2;
        return whjgU2;
    }

    public static final SLvc5Mh ICM9sxe(UI_l8wZe[] l8wzeArr, SLvc5Mh sLvc5Mh, SLvc5Mh sLvc5Mh2) {
        SLvc5Mh sLvc5Mh3 = SLvc5Mh.LyrUgTu;
        EvFWE1Xom evFWE1Xom = new EvFWE1Xom(sLvc5Mh3);
        evFWE1Xom.wZgCypW = sLvc5Mh3;
        for (UI_l8wZe l8wze : l8wzeArr) {
            GYt7G gYt7G = (GYt7G) l8wze.ul9uLJUM;
            if (l8wze.ezDzCv6 || !sLvc5Mh.containsKey(gYt7G)) {
                evFWE1Xom.put(gYt7G, gYt7G.ezDzCv6(l8wze, (qSmQx) sLvc5Mh2.get(gYt7G)));
            }
        }
        return evFWE1Xom.f6rOkeW();
    }

    public static Float IexGxNR(wrznDVW wrzndvw, m9fuUr m9fuur, ixiNe ixine, float f, H2ruV h2ruV) {
        boolean Ads_z = wrzndvw.ETXmI;
        m9fuur.getClass();
        ixine.getClass();
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        if (!(((bR5hKZl9 instanceof uPkbNEF) || EffectDef_kpF3wsvz.efpUr(bR5hKZl9, xnXlp.f6rOkeW)) ? true : ((bR5hKZl9 instanceof WqvhZ9) || (bR5hKZl9 instanceof Qcmk62) || (bR5hKZl9 instanceof p1HJVeMJ1) || (bR5hKZl9 instanceof hXQHzPE1) || (bR5hKZl9 instanceof CHcog)) ? false : Ads_z)) {
            return null;
        }
        uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
        if (upkbnef != null) {
            PoseTrack_gUo9vfan guo9vfan = upkbnef.f6rOkeW;
            if (h2ruV == null) {
                h2ruV = guo9vfan.ul9uLJUM.whjgU();
            }
            H2ruV ICM9sxe = EffectDef_vg0.ICM9sxe(h2ruV, m9fuur, guo9vfan.HFMOOd6dn, guo9vfan.pCMOplmOO);
            return Float.valueOf(new float[]{Graphics_yhKfRoIU.kYyJL6z(ixine, f, ICM9sxe.f6rOkeW, ICM9sxe.whjgU, -ICM9sxe.ezDzCv6), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6}[0]);
        }
        if (!Ads_z) {
            return Float.valueOf((f / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d))));
        }
        k2Ltq f6rOkeW2 = wrzndvw.f6rOkeW();
        if (f6rOkeW2.whjgU() <= TimelineKeyframeEngine.ezDzCv6 || f6rOkeW2.f6rOkeW() <= TimelineKeyframeEngine.ezDzCv6) {
            return Float.valueOf(Graphics_yhKfRoIU.kYyJL6z(ixine, f, m9fuur.f6rOkeW, m9fuur.whjgU, m9fuur.ADIKda));
        }
        float[] j8bBm6Bc = EffectDef_rFNUJbAal.j8bBm6Bc(EffectDef_rFNUJbAal.wG8XtF(m9fuur, f6rOkeW2.whjgU(), f6rOkeW2.f6rOkeW()), ixine, f);
        return Float.valueOf((j8bBm6Bc[2] * m9fuur.pCMOplmOO) + (j8bBm6Bc[1] * m9fuur.HFMOOd6dn) + j8bBm6Bc[0]);
    }

    public static List IlzY9q(long j, long j2, boolean Ads_z) {
        if (j2 <= j) {
            return iSrlW8ZYG.ADIKda;
        }
        int i = Ads_z ? 8 : 4;
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            float f = (i2 + 0.5f) / i;
            long RJNeFuOXC = ModelVideoImportPipeline.RJNeFuOXC(((j2 - j) * f) + j);
            if (RJNeFuOXC < 0) {
                RJNeFuOXC = 0;
            }
            arrayList.add(new s7imT48h(RJNeFuOXC, f));
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x002c, code lost:
    
        r2 = defpackage.tIm1TTabZ.UhKhm3qDn;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        return defpackage.tIm1TTabZ.LjzdkTaiR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        if (r2.equals("green") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
    
        if (r2.equals("blue") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        r2 = defpackage.tIm1TTabZ.UhKhm3qDn;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
    
        return defpackage.tIm1TTabZ.j8bBm6Bc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
        if (r2.equals("biru") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
    
        if (r2.equals("red") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2.equals("merah") != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0055, code lost:
    
        r2 = defpackage.tIm1TTabZ.UhKhm3qDn;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0059, code lost:
    
        return defpackage.tIm1TTabZ.wG8XtF;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
    
        if (r2.equals("hijau") == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long JDp16(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        switch (lowerCase.hashCode()) {
            case 112785:
                break;
            case 3024074:
                break;
            case 3027034:
                break;
            case 98619139:
                break;
            case 99279229:
                break;
            case 103785345:
                break;
            default:
                DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
                return XcKdE5p6S.jFnKp;
        }
    }

    public static final String JYycKj(String str, String str2, String str3) {
        str.getClass();
        return T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(str, "%P%", str2), "%FN%", str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Je7HgT(float[] fArr, float[] fArr2, ArrayList arrayList, int[] iArr, Xf9BNCqkM xf9BNCqkM, Graphics_hp hpVar, ArrayList arrayList2) {
        int i;
        Graphics_hp hpVar2;
        int i2;
        float[] fArr3;
        float f6rOkeW2;
        float bZnQgG;
        int i3;
        ArrayList arrayList3 = arrayList2;
        if (hpVar == null) {
            List pKfbhz1 = BVWVeKmIb.pKfbhz1(arrayList3, new c4uZ0(fArr, 4, fArr2));
            for (int i4 = 0; i4 < pKfbhz1.size(); i4 = i3) {
                i3 = i4 + 1;
                while (i3 < pKfbhz1.size()) {
                    float VIhQS3 = VIhQS3(fArr, fArr2, (YzEEgW9) pKfbhz1.get(i3 - 1));
                    float VIhQS32 = VIhQS3(fArr, fArr2, (YzEEgW9) pKfbhz1.get(i3));
                    if (Math.abs(VIhQS3 - VIhQS32) > Math.max(0.05f, Math.max(Math.abs(VIhQS3), Math.abs(VIhQS32)) * 1.0E-5f)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                Iterator it = BVWVeKmIb.pKfbhz1(pKfbhz1.subList(i4, i3), new H6eEapd(24)).iterator();
                while (it.hasNext()) {
                    arrayList.add(((YzEEgW9) it.next()).f6rOkeW());
                }
            }
            return;
        }
        Graphics_hp hpVar3 = (Graphics_hp) hpVar.ETXmI;
        Graphics_hp hpVar4 = (Graphics_hp) hpVar.yzolvGg;
        Uyu850x6 uyu850x6 = (Uyu850x6) hpVar.AAWjF6fH;
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList3.size();
        for (int i5 = 0; i5 < size; i5 = i) {
            Object obj = arrayList3.get(i5);
            int i6 = i5 + 1;
            YzEEgW9 yzEEgW9 = (YzEEgW9) obj;
            float[] fArr4 = uyu850x6.pCMOplmOO;
            mrI7fr mri7fr = new mrI7fr(fArr4[0], fArr4[1], fArr4[2], uyu850x6.ADIKda);
            List list = yzEEgW9.ezDzCv6;
            List list2 = yzEEgW9.ul9uLJUM;
            cXT2gRp cxt2grp = yzEEgW9.whjgU;
            k2fALI6 k2fali6 = yzEEgW9.f6rOkeW;
            int i7 = size;
            ArrayList vm8bbaTX = vughN.vm8bbaTX(list);
            if (cxt2grp != null) {
                i = i6;
                if (cxt2grp.whjgU.contains(mri7fr) && DepthMeshTextureRenderer.ABtCvv(vm8bbaTX, mri7fr)) {
                    int Ads_i8 = iArr[0];
                    if (Ads_i8 > 0) {
                        iArr[0] = Ads_i8 - 1;
                        String str = uyu850x6.f6rOkeW;
                        R0EH4gGPy r0EH4gGPy = new R0EH4gGPy(mri7fr, true, str);
                        hpVar2 = hpVar3;
                        R0EH4gGPy r0EH4gGPy2 = new R0EH4gGPy(mri7fr, false, str);
                        arrayList4.add(new YzEEgW9(k2fali6, cxt2grp, DepthMeshTextureRenderer.VqSO4Lt(list, r0EH4gGPy), BVWVeKmIb.Iae6nVod2(list2, r0EH4gGPy)));
                        arrayList5.add(new YzEEgW9(k2fali6, cxt2grp, DepthMeshTextureRenderer.VqSO4Lt(list, r0EH4gGPy2), BVWVeKmIb.Iae6nVod2(list2, r0EH4gGPy2)));
                        arrayList3 = arrayList2;
                        hpVar3 = hpVar2;
                        size = i7;
                    } else {
                        hpVar2 = hpVar3;
                        i2 = 0;
                        xf9BNCqkM.invoke(k2fali6.f6rOkeW);
                        if (vm8bbaTX.isEmpty()) {
                            int UI_i9 = 3;
                            float[] fArr5 = new float[3];
                            int i10 = i2;
                            while (i10 < UI_i9) {
                                int size2 = vm8bbaTX.size();
                                double d = 0.0d;
                                while (i2 < size2) {
                                    Object obj2 = vm8bbaTX.get(i2);
                                    i2++;
                                    d += ((float[]) obj2)[i10];
                                    vm8bbaTX = vm8bbaTX;
                                    i10 = i10;
                                }
                                int i11 = i10;
                                fArr5[i11] = ((float) d) / vm8bbaTX.size();
                                i10 = i11 + 1;
                                UI_i9 = 3;
                                i2 = 0;
                            }
                            fArr3 = fArr5;
                        } else {
                            fArr3 = k2fali6.ezDzCv6;
                        }
                        f6rOkeW2 = uyu850x6.f6rOkeW(fArr3);
                        bZnQgG = bZnQgG(fArr3);
                        if (f6rOkeW2 <= bZnQgG) {
                            arrayList4.add(yzEEgW9);
                        } else if (f6rOkeW2 < (-bZnQgG)) {
                            arrayList5.add(yzEEgW9);
                        } else {
                            arrayList6.add(yzEEgW9);
                        }
                        arrayList3 = arrayList2;
                        hpVar3 = hpVar2;
                        size = i7;
                    }
                }
            } else {
                i = i6;
            }
            hpVar2 = hpVar3;
            i2 = 0;
            if (vm8bbaTX.isEmpty()) {
            }
            f6rOkeW2 = uyu850x6.f6rOkeW(fArr3);
            bZnQgG = bZnQgG(fArr3);
            if (f6rOkeW2 <= bZnQgG) {
            }
            arrayList3 = arrayList2;
            hpVar3 = hpVar2;
            size = i7;
        }
        Graphics_hp hpVar5 = hpVar3;
        boolean Ads_z = uyu850x6.f6rOkeW(fArr) >= TimelineKeyframeEngine.ezDzCv6;
        Je7HgT(fArr, fArr2, arrayList, iArr, xf9BNCqkM, Ads_z ? hpVar4 : hpVar5, Ads_z ? arrayList5 : arrayList4);
        ArrayList arrayList7 = (ArrayList) hpVar.QVd7WzeM;
        ArrayList arrayList8 = new ArrayList(vughN.nRQYckxJL(arrayList7, 10));
        int size3 = arrayList7.size();
        int i12 = 0;
        while (i12 < size3) {
            Object obj3 = arrayList7.get(i12);
            i12++;
            arrayList8.add(new EWq0W((j7r8eGMa2) obj3, null, null, 6));
        }
        ArrayList arrayList9 = new ArrayList(vughN.nRQYckxJL(arrayList6, 10));
        int size4 = arrayList6.size();
        int i13 = 0;
        while (i13 < size4) {
            Object obj4 = arrayList6.get(i13);
            i13++;
            arrayList9.add(((YzEEgW9) obj4).f6rOkeW());
        }
        Iterator it2 = BVWVeKmIb.pKfbhz1(BVWVeKmIb.UwABhz(arrayList9, arrayList8), new H6eEapd(25)).iterator();
        while (it2.hasNext()) {
            arrayList.add((EWq0W) it2.next());
        }
        Je7HgT(fArr, fArr2, arrayList, iArr, xf9BNCqkM, Ads_z ? hpVar5 : hpVar4, Ads_z ? arrayList4 : arrayList5);
    }

    public static final ArrayList K9OlLG(int i, int i2, int i3) {
        int i4 = i - ((i2 - 1) * i3);
        int i5 = i4 / i2;
        int i6 = i4 % i2;
        ArrayList arrayList = new ArrayList(i2);
        int i7 = 0;
        while (i7 < i2) {
            arrayList.add(Integer.valueOf((i7 < i6 ? 1 : 0) + i5));
            i7++;
        }
        return arrayList;
    }

    public static final ArrayList LjzdkTaiR(List list, OeH2scV0n oeH2scV0n) {
        FSKUaP fSKUaP;
        if (!((Boolean) oeH2scV0n.f6rOkeW()).booleanValue()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            udNi3OR udni3or = (udNi3OR) list.get(i2);
            Object wDcZsq = udni3or.wDcZsq();
            wDcZsq.getClass();
            MLInfer_ZNhSUO zNhSUO = ((dkLJlX9z) wDcZsq).f6rOkeW;
            PoseTrack_Q0Ig1 q0Ig1 = (PoseTrack_Q0Ig1) zNhSUO.AAWjF6fH;
            EMVySC3 eMVySC3 = (EMVySC3) zNhSUO.QVd7WzeM;
            QM13DLl5f qM13DLl5f = (QM13DLl5f) q0Ig1.f6rOkeW.getValue();
            if (qM13DLl5f == null) {
                fSKUaP = new FSKUaP(i, i, new t8uXYFVy(27));
            } else {
                EMVySC3 ezDzCv62 = PoseTrack_Q0Ig1.ezDzCv6(eMVySC3, qM13DLl5f);
                if (ezDzCv62 == null) {
                    fSKUaP = new FSKUaP(i, i, new t8uXYFVy(28));
                } else {
                    ulLZ5hwB udFZ2CUi = Timeline_vOY1MgJ.udFZ2CUi(qM13DLl5f.ADIKda(ezDzCv62.whjgU, ezDzCv62.ezDzCv6).pCMOplmOO());
                    fSKUaP = new FSKUaP(udFZ2CUi.ul9uLJUM(), udFZ2CUi.whjgU(), new G6YF8r(7, udFZ2CUi));
                }
            }
            int i3 = fSKUaP.ADIKda;
            int i4 = fSKUaP.AAWjF6fH;
            arrayList.add(new DataModel_yluye(udni3or.efpUr(EffectDef_t4.ADIKda(i3, i3, i4, i4)), (OeH2scV0n) fSKUaP.QVd7WzeM));
        }
        return arrayList;
    }

    public static final Graphics_o35Jb LyrUgTu() {
        return new Graphics_o35Jb(new Paint(7));
    }

    public static float M2b6zB(float f, float f2, float f3) {
        return Math.max(f3, TimelineKeyframeEngine.ezDzCv6) * Math.max(f2, TimelineKeyframeEngine.ezDzCv6) * Math.max(f, TimelineKeyframeEngine.ezDzCv6) * 0.5f;
    }

    public static final boolean NypfFTf(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static int Nz1TwXGk(uJBfz2bD ujbfz2bd, long j) {
        long kYyJL6z = ujbfz2bd.kYyJL6z();
        if (kYyJL6z <= 100000 && j * kYyJL6z <= ujbfz2bd.ADIKda - ujbfz2bd.AAWjF6fH) {
            return (int) kYyJL6z;
        }
        throw new keeKZkM(XD4qzL8.wZgCypW, "descriptor count " + kYyJL6z);
    }

    public static final long O6GpiiET(JA4Hu jA4Hu, G47j96X g47j96X, G47j96X g47j96X2, int i) {
        long vnhhF08tq = vnhhF08tq(jA4Hu, g47j96X, i);
        if (daAp3zg.ezDzCv6(vnhhF08tq)) {
            return daAp3zg.whjgU;
        }
        long vnhhF08tq2 = vnhhF08tq(jA4Hu, g47j96X2, i);
        if (daAp3zg.ezDzCv6(vnhhF08tq2)) {
            return daAp3zg.whjgU;
        }
        int i2 = (int) (vnhhF08tq >> 32);
        int i3 = (int) (vnhhF08tq2 & 4294967295L);
        return PoseTrack_ATPsxy9L.HFMOOd6dn(Math.min(i2, i2), Math.max(i3, i3));
    }

    public static float OR3ZV9Ue(float f, float f2) {
        return f > TimelineKeyframeEngine.ezDzCv6 ? ((f2 / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d)))) / f : TimelineKeyframeEngine.ezDzCv6;
    }

    public static final void QVd7WzeM(final TYxuuP tYxuuP, final dLG4I dlg4i, final xxxBs8 xxxbs8, boolean Ads_z, k9aSAXlAz k9asaxlaz, final HZG6iE9 hZG6iE9, final HZG6iE9 hZG6iE92, sQ1y4Win sq1y4win, Mh1YfN8t mh1YfN8t, XpHwyHLfo xpHwyHLfo, final boolean z2, int i, int i2, QSmcwHoKz qSmcwHoKz, final g1HAniyh g1haniyh, PoseTrack_A9wpCYS a9wpCYS, final int i3) {
        PoseTrack_A9wpCYS a9wpCYS2;
        final boolean z3;
        final k9aSAXlAz k9asaxlaz2;
        final sQ1y4Win sq1y4win2;
        final Mh1YfN8t mh1YfN8t2;
        final XpHwyHLfo xpHwyHLfo2;
        final int i4;
        final int i5;
        final QSmcwHoKz qSmcwHoKz2;
        k9aSAXlAz k9asaxlaz3;
        sQ1y4Win sq1y4win3;
        Mh1YfN8t mh1YfN8t3;
        boolean Ads_z4;
        int i6;
        QSmcwHoKz f6rOkeW2;
        XpHwyHLfo xpHwyHLfo3;
        int i7;
        XpHwyHLfo xpHwyHLfo4;
        boolean z5;
        a9wpCYS.tGbU5au(2057288437);
        int Ads_i8 = i3 | (a9wpCYS.HFMOOd6dn(tYxuuP) ? 4 : 2) | (a9wpCYS.ADIKda(dlg4i) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 256 : 128) | 918645760;
        if (a9wpCYS.EdgpIq(Ads_i8 & 1, ((306783379 & Ads_i8) == 306783378 && ((22 | (a9wpCYS.HFMOOd6dn(g1haniyh) ? (char) 256 : (char) 128)) & Token.DOTDOT) == 146) ? false : true)) {
            a9wpCYS.nRQYckxJL();
            if ((i3 & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                k9asaxlaz3 = (k9aSAXlAz) a9wpCYS.QVd7WzeM(PoseTrack_SOH0xex.f6rOkeW);
                Analytics_BvM6dqV bvM6dqV = Graphics_k91.efpUr;
                Mh1YfN8t mh1YfN8t4 = Mh1YfN8t.l844Z;
                XpHwyHLfo xpHwyHLfo5 = XpHwyHLfo.ezDzCv6;
                int UI_i9 = z2 ? 1 : Integer.MAX_VALUE;
                sq1y4win3 = bvM6dqV;
                mh1YfN8t3 = mh1YfN8t4;
                Ads_z4 = true;
                i6 = 1;
                f6rOkeW2 = dFlWMLlNw.f6rOkeW(Timeline_lEaEuxc.l844Z, a9wpCYS);
                xpHwyHLfo3 = xpHwyHLfo5;
                i7 = UI_i9;
            } else {
                a9wpCYS.VIhQS3();
                Ads_z4 = Ads_z;
                k9asaxlaz3 = k9asaxlaz;
                sq1y4win3 = sq1y4win;
                mh1YfN8t3 = mh1YfN8t;
                xpHwyHLfo3 = xpHwyHLfo;
                i7 = i;
                i6 = i2;
                f6rOkeW2 = qSmcwHoKz;
            }
            a9wpCYS.qLct9R1Ik();
            a9wpCYS.rinpGNjq6(-502250010);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = H6OWkXZ5h.ETXmI(a9wpCYS);
            }
            fz3a4 fz3a4Var = (fz3a4) NypfFTf;
            a9wpCYS.VqSO4Lt(false);
            a9wpCYS.rinpGNjq6(1369277167);
            long ezDzCv62 = k9asaxlaz3.ezDzCv6();
            if (ezDzCv62 != 16) {
                z5 = false;
                xpHwyHLfo4 = xpHwyHLfo3;
            } else {
                boolean booleanValue = ((Boolean) EffectDef_merbN6e.LjzdkTaiR(fz3a4Var, a9wpCYS, 0).getValue()).booleanValue();
                if (Ads_z4) {
                    xpHwyHLfo4 = xpHwyHLfo3;
                    ezDzCv62 = booleanValue ? g1haniyh.f6rOkeW : g1haniyh.whjgU;
                } else {
                    xpHwyHLfo4 = xpHwyHLfo3;
                    ezDzCv62 = g1haniyh.ezDzCv6;
                }
                z5 = false;
            }
            long j = ezDzCv62;
            a9wpCYS.VqSO4Lt(z5);
            k9aSAXlAz l844Z2 = k9asaxlaz3.l844Z(new k9aSAXlAz(j, 0L, null, null, null, null, 0L, 0, 0L, null, 16777214));
            XpHwyHLfo xpHwyHLfo6 = xpHwyHLfo4;
            k9aSAXlAz k9asaxlaz4 = k9asaxlaz3;
            Mh1YfN8t mh1YfN8t5 = mh1YfN8t3;
            a9wpCYS2 = a9wpCYS;
            EffectDef_gFtJR2g0.ezDzCv6(pThg53.f6rOkeW.f6rOkeW(g1haniyh.QVd7WzeM), EffectDef_ahYTF0COw.ABtCvv(-2094276683, new PoseTrack_u0CAftCw(xxxbs8, hZG6iE9, g1haniyh, tYxuuP, dlg4i, Ads_z4, l844Z2, mh1YfN8t5, xpHwyHLfo6, z2, i7, i6, sq1y4win3, fz3a4Var, hZG6iE92, f6rOkeW2), a9wpCYS2), a9wpCYS2, 56);
            z3 = Ads_z4;
            xpHwyHLfo2 = xpHwyHLfo6;
            qSmcwHoKz2 = f6rOkeW2;
            k9asaxlaz2 = k9asaxlaz4;
            mh1YfN8t2 = mh1YfN8t5;
            sq1y4win2 = sq1y4win3;
            i5 = i6;
            i4 = i7;
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
            z3 = Ads_z;
            k9asaxlaz2 = k9asaxlaz;
            sq1y4win2 = sq1y4win;
            mh1YfN8t2 = mh1YfN8t;
            xpHwyHLfo2 = xpHwyHLfo;
            i4 = i;
            i5 = i2;
            qSmcwHoKz2 = qSmcwHoKz;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(dlg4i, xxxbs8, z3, k9asaxlaz2, hZG6iE9, hZG6iE92, sq1y4win2, mh1YfN8t2, xpHwyHLfo2, z2, i4, i5, qSmcwHoKz2, g1haniyh, i3) { // from class: jDyEhJJD
                public final /* synthetic */ dLG4I AAWjF6fH;
                public final /* synthetic */ boolean ETXmI;
                public final /* synthetic */ sQ1y4Win K9OlLG;
                public final /* synthetic */ g1HAniyh LjzdkTaiR;
                public final /* synthetic */ HZG6iE9 LyrUgTu;
                public final /* synthetic */ int O6GpiiET;
                public final /* synthetic */ xxxBs8 QVd7WzeM;
                public final /* synthetic */ Mh1YfN8t VqSO4Lt;
                public final /* synthetic */ XpHwyHLfo qLct9R1Ik;
                public final /* synthetic */ int rGxYDgGQl;
                public final /* synthetic */ boolean rj2oTU;
                public final /* synthetic */ QSmcwHoKz v1apS;
                public final /* synthetic */ HZG6iE9 wZgCypW;
                public final /* synthetic */ k9aSAXlAz yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1572865);
                    EffectDef_IbZHUkiv.QVd7WzeM(TYxuuP.this, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final TOx3m RJNeFuOXC(List list) {
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nF7oh nf7oh = (nF7oh) it.next();
            arrayList.add(new YQP01l5q(nf7oh.whjgU, nf7oh.ezDzCv6));
        }
        return new TOx3m(arrayList);
    }

    public static final void UgSSdblux(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, String str, boolean Ads_z) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(1789543727);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 32 : 16) | (a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 K9OlLG = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), false, null, null, oeH2scV0n, 15), TimelineKeyframeEngine.ezDzCv6, 10.0f, 1);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            PKZt48 rDKpR1 = Ads_z ? EffectDef_vg0.rDKpR1() : EffectDef_dw.j8bBm6Bc();
            long j = XcKdE5p6S.nxY6Wnl;
            PoseTrack_kDhNd.f6rOkeW(rDKpR1, str, K1RHrz.wZgCypW(ag92vGOx1, 18.0f), j, a9wpCYS2, ((i2 << 3) & Token.DOT) | 3456, 0);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 6.0f));
            PoseTrack_SOH0xex.whjgU(str, null, j, EffectDef_swMCD5Wa.kYyJL6z(12), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 1597824, 0, 262058);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new afaSqG95r(str, Ads_z, oeH2scV0n, i, 3);
        }
    }

    public static final boolean UhKhm3qDn(int i) {
        int type;
        return (!w1oFEcp8(i) || (type = Character.getType(i)) == 14 || type == 13 || i == 10) ? false : true;
    }

    public static final float VIhQS3(float[] fArr, float[] fArr2, YzEEgW9 yzEEgW9) {
        Iterator it = new yLL1s(0, 2, 1).iterator();
        double d = 0.0d;
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return (float) d;
            }
            int nextInt = vga4y9fVar.nextInt();
            d += (yzEEgW9.f6rOkeW.ezDzCv6[nextInt] - fArr[nextInt]) * fArr2[nextInt];
        }
    }

    public static final boolean VqSO4Lt(View view, View view2) {
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view.getParent()) {
                return true;
            }
        }
        return false;
    }

    public static final Object WfEYtijf(SLvc5Mh sLvc5Mh, GYt7G gYt7G) {
        gYt7G.getClass();
        Object obj = sLvc5Mh.get(gYt7G);
        if (obj == null) {
            obj = gYt7G.whjgU();
        }
        return ((qSmQx) obj).f6rOkeW(sLvc5Mh);
    }

    public static float bZnQgG(float[] fArr) {
        return Math.max(0.05f, Math.max(Math.abs(fArr[0]), Math.max(Math.abs(fArr[1]), Math.abs(fArr[2]))) * 1.0E-5f);
    }

    public static final Set efpUr(f84bunf f84bunfVar) {
        f84bunfVar.getClass();
        if (f84bunfVar instanceof VUoe0yO) {
            return ((VUoe0yO) f84bunfVar).whjgU();
        }
        HashSet hashSet = new HashSet(f84bunfVar.UgSSdblux());
        int UgSSdblux2 = f84bunfVar.UgSSdblux();
        for (int i = 0; i < UgSSdblux2; i++) {
            hashSet.add(f84bunfVar.HFMOOd6dn(i));
        }
        return hashSet;
    }

    public static final void ezDzCv6(String str, long j, boolean Ads_z, OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        a9wpCYS.tGbU5au(-808093584);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.UgSSdblux(j) ? 32 : 16) | (a9wpCYS.pCMOplmOO(Ads_z) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(oeH2scV0n) ? 2048 : 1024) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 16384 : 8192);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(xxxbs8, 26.0f), kw71SC.whjgU(6.0f)), Ads_z ? FLGa5.ezDzCv6(j, 0.22f) : XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z);
            boolean z2 = (i2 & 7168) == 2048;
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (z2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new TdWgjhvIa(3, oeH2scV0n);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 K9OlLG = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf, 15), 8.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_SOH0xex.whjgU(str, null, Ads_z ? j : XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 1597440, 0, 262058);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_coblha(str, j, Ads_z, oeH2scV0n, xxxbs8, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f6rOkeW(final Zmx3Uz2p zmx3Uz2p, final xxxBs8 xxxbs8, final k9aSAXlAz k9asaxlaz, dLG4I dlg4i, final int i, boolean Ads_z, final int i2, int i3, Map map, final kfyfeIs kfyfeis, PoseTrack_A9wpCYS a9wpCYS, final int i4, final int i5, final int i6) {
        int i7;
        k9aSAXlAz k9asaxlaz2;
        int Ads_i8;
        boolean z2;
        int UI_i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        dLG4I dlg4i2;
        final Map map2;
        final int i15;
        final boolean z3;
        d1j8kzvbl v1apS;
        boolean Ads_z4;
        boolean z5;
        Map map3;
        boolean z6;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1343466571);
        if ((i4 & 6) == 0) {
            i7 = (a9wpCYS2.HFMOOd6dn(zmx3Uz2p) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= a9wpCYS2.HFMOOd6dn(xxxbs8) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            k9asaxlaz2 = k9asaxlaz;
            i7 |= a9wpCYS2.HFMOOd6dn(k9asaxlaz2) ? 256 : Token.CATCH;
        } else {
            k9asaxlaz2 = k9asaxlaz;
        }
        int i16 = i6 & 8;
        if (i16 != 0) {
            i7 |= 3072;
        } else if ((i4 & 3072) == 0) {
            i7 |= a9wpCYS2.ADIKda(dlg4i) ? 2048 : 1024;
            if ((i4 & 24576) == 0) {
                i7 |= a9wpCYS2.l844Z(i) ? 16384 : 8192;
            }
            Ads_i8 = i6 & 32;
            if (Ads_i8 == 0) {
                i7 |= 196608;
            } else if ((196608 & i4) == 0) {
                z2 = Ads_z;
                i7 |= a9wpCYS2.pCMOplmOO(z2) ? 131072 : Parser.ARGC_LIMIT;
                if ((i4 & 1572864) == 0) {
                    i7 |= a9wpCYS2.l844Z(i2) ? 1048576 : 524288;
                }
                UI_i9 = i6 & Token.CATCH;
                if (UI_i9 != 0) {
                    i7 |= 12582912;
                    i10 = i3;
                } else {
                    i10 = i3;
                    if ((i4 & 12582912) == 0) {
                        i7 |= a9wpCYS2.l844Z(i10) ? 8388608 : 4194304;
                    }
                }
                int i17 = i7;
                i11 = i6 & 256;
                if (i11 != 0) {
                    i17 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    i12 = i11;
                    i17 |= a9wpCYS2.ADIKda(map) ? 67108864 : 33554432;
                    i13 = i17 | 805306368;
                    if ((i5 & 6) != 0) {
                        i14 = i5 | ((i5 & 8) == 0 ? a9wpCYS2.HFMOOd6dn(kfyfeis) : a9wpCYS2.ADIKda(kfyfeis) ? 4 : 2);
                    } else {
                        i14 = i5;
                    }
                    boolean z7 = false;
                    if (a9wpCYS2.EdgpIq(i13 & 1, (i13 & 306783379) == 306783378 || (i14 & 3) != 2)) {
                        a9wpCYS2.VIhQS3();
                        dlg4i2 = dlg4i;
                        map2 = map;
                        i15 = i10;
                        z3 = z2;
                    } else {
                        dLG4I dlg4i3 = i16 != 0 ? null : dlg4i;
                        if (Ads_i8 != 0) {
                            z2 = true;
                        }
                        int i18 = UI_i9 != 0 ? 1 : i10;
                        Map map4 = i12 != 0 ? LQieKsISC.ADIKda : map;
                        EffectDef_merbN6e.vm8bbaTX(i18, i2);
                        if (a9wpCYS2.QVd7WzeM(gQcdRh4FX.f6rOkeW) != null) {
                            Analytics_hLre3N.K9OlLG();
                            return;
                        }
                        a9wpCYS2.rinpGNjq6(1588771313);
                        a9wpCYS2.VqSO4Lt(false);
                        DataModel_yluye yluyeVar = duQ2EQ.f6rOkeW;
                        int length = zmx3Uz2p.AAWjF6fH.length();
                        List list = zmx3Uz2p.ADIKda;
                        if (list != null) {
                            int size = list.size();
                            int i19 = 0;
                            while (i19 < size) {
                                EMVySC3 eMVySC3 = (EMVySC3) list.get(i19);
                                if ((eMVySC3.f6rOkeW instanceof QVMfqpGX2) && "androidx.compose.foundation.text.inlineContent".equals(eMVySC3.ul9uLJUM)) {
                                    int i20 = eMVySC3.whjgU;
                                    int DataModel_i21 = eMVySC3.ezDzCv6;
                                    Ads_z4 = false;
                                    if (xzP9E.whjgU(0, length, i20, DataModel_i21)) {
                                        z5 = true;
                                        break;
                                    }
                                } else {
                                    Ads_z4 = false;
                                }
                                i19++;
                                z7 = Ads_z4;
                            }
                        }
                        Ads_z4 = z7;
                        z5 = Ads_z4;
                        boolean UgSSdblux2 = EffectDef_b7ZaW2Sr.UgSSdblux(zmx3Uz2p);
                        Cx6aSDZpW cx6aSDZpW = (Cx6aSDZpW) a9wpCYS2.QVd7WzeM(RyRPy.QVd7WzeM);
                        if (z5 || UgSSdblux2) {
                            dlg4i2 = dlg4i3;
                            boolean z8 = z2;
                            a9wpCYS2.rinpGNjq6(1590033974);
                            boolean z9 = (i13 & 14) == 4 ? true : Ads_z4;
                            Object NypfFTf = a9wpCYS2.NypfFTf();
                            Object obj = FIgRr.f6rOkeW;
                            if (z9 || NypfFTf == obj) {
                                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(zmx3Uz2p);
                                a9wpCYS2.IlzY9q(NypfFTf);
                            }
                            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
                            Zmx3Uz2p zmx3Uz2p2 = (Zmx3Uz2p) bcoboemnl.getValue();
                            boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(bcoboemnl);
                            Object NypfFTf2 = a9wpCYS2.NypfFTf();
                            if (HFMOOd6dn2 || NypfFTf2 == obj) {
                                NypfFTf2 = new QIjc9iU(bcoboemnl, 6);
                                a9wpCYS2.IlzY9q(NypfFTf2);
                            }
                            int i22 = i13 << 6;
                            int i23 = i18;
                            Map map5 = map4;
                            ADIKda(xxxbs8, zmx3Uz2p2, dlg4i2, z5, map5, k9asaxlaz, i, z8, i2, i23, cx6aSDZpW, (dLG4I) NypfFTf2, kfyfeis, a9wpCYS2, ((i13 >> 3) & 910) | ((i13 >> 12) & 57344) | ((i13 << 9) & 458752) | (3670016 & i22) | (29360128 & i22) | (234881024 & i22) | (i22 & 1879048192), ((i13 >> 21) & 896) | (57344 & (i14 << 12)));
                            map3 = map5;
                            z6 = z8;
                            i18 = i23;
                            a9wpCYS2 = a9wpCYS2;
                            a9wpCYS2.VqSO4Lt(false);
                        } else {
                            a9wpCYS2.rinpGNjq6(1589018166);
                            Wj3s2K.f6rOkeW(zmx3Uz2p, k9asaxlaz2, cx6aSDZpW, null, a9wpCYS2, (i13 & 14) | 3072 | ((i13 >> 3) & Token.DOT));
                            dLG4I dlg4i4 = dlg4i3;
                            z6 = z2;
                            xxxBs8 krCyMP = krCyMP(xxxbs8, zmx3Uz2p, k9asaxlaz, dlg4i4, i, z6, i2, i18, cx6aSDZpW, null, null, null, kfyfeis);
                            dlg4i2 = dlg4i4;
                            PoseTrack_Onhx0 onhx0 = PoseTrack_Onhx0.UgSSdblux;
                            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, krCyMP);
                            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
                            msyZfDThs.whjgU.getClass();
                            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                            a9wpCYS2.WfEYtijf();
                            if (a9wpCYS2.w1oFEcp8) {
                                a9wpCYS2.ETXmI(kJ6awnFR5);
                            } else {
                                a9wpCYS2.tbvUv();
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, onhx0);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
                            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
                            }
                            a9wpCYS2.VqSO4Lt(true);
                            a9wpCYS2.VqSO4Lt(false);
                            a9wpCYS2 = a9wpCYS2;
                            map3 = map4;
                        }
                        map2 = map3;
                        z3 = z6;
                        i15 = i18;
                    }
                    v1apS = a9wpCYS2.v1apS();
                    if (v1apS == null) {
                        final dLG4I dlg4i5 = dlg4i2;
                        v1apS.ul9uLJUM = new HZG6iE9() { // from class: Np7d6n
                            @Override // defpackage.HZG6iE9
                            public final Object invoke(Object obj2, Object obj3) {
                                ((Integer) obj3).getClass();
                                int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i4 | 1);
                                int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i5);
                                EffectDef_IbZHUkiv.f6rOkeW(Zmx3Uz2p.this, xxxbs8, k9asaxlaz, dlg4i5, i, z3, i2, i15, map2, kfyfeis, (PoseTrack_A9wpCYS) obj2, YjE2wtb2, YjE2wtb22, i6);
                                return RHta768t.f6rOkeW;
                            }
                        };
                        return;
                    }
                    return;
                }
                i12 = i11;
                i13 = i17 | 805306368;
                if ((i5 & 6) != 0) {
                }
                boolean z72 = false;
                if (a9wpCYS2.EdgpIq(i13 & 1, (i13 & 306783379) == 306783378 || (i14 & 3) != 2)) {
                }
                v1apS = a9wpCYS2.v1apS();
                if (v1apS == null) {
                }
            }
            z2 = Ads_z;
            if ((i4 & 1572864) == 0) {
            }
            UI_i9 = i6 & Token.CATCH;
            if (UI_i9 != 0) {
            }
            int i172 = i7;
            i11 = i6 & 256;
            if (i11 != 0) {
            }
            i12 = i11;
            i13 = i172 | 805306368;
            if ((i5 & 6) != 0) {
            }
            boolean z722 = false;
            if (a9wpCYS2.EdgpIq(i13 & 1, (i13 & 306783379) == 306783378 || (i14 & 3) != 2)) {
            }
            v1apS = a9wpCYS2.v1apS();
            if (v1apS == null) {
            }
        }
        if ((i4 & 24576) == 0) {
        }
        Ads_i8 = i6 & 32;
        if (Ads_i8 == 0) {
        }
        z2 = Ads_z;
        if ((i4 & 1572864) == 0) {
        }
        UI_i9 = i6 & Token.CATCH;
        if (UI_i9 != 0) {
        }
        int i1722 = i7;
        i11 = i6 & 256;
        if (i11 != 0) {
        }
        i12 = i11;
        i13 = i1722 | 805306368;
        if ((i5 & 6) != 0) {
        }
        boolean z7222 = false;
        if (a9wpCYS2.EdgpIq(i13 & 1, (i13 & 306783379) == 306783378 || (i14 & 3) != 2)) {
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS == null) {
        }
    }

    public static final f84bunf[] j8bBm6Bc(List list) {
        f84bunf[] f84bunfVarArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (f84bunfVarArr = (f84bunf[]) list.toArray(new f84bunf[0])) == null) ? ul9uLJUM : f84bunfVarArr;
    }

    public static final long kYyJL6z(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        return (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
    }

    public static final xxxBs8 krCyMP(xxxBs8 xxxbs8, Zmx3Uz2p zmx3Uz2p, k9aSAXlAz k9asaxlaz, dLG4I dlg4i, int i, boolean Ads_z, int i2, int i3, Cx6aSDZpW cx6aSDZpW, List list, dLG4I dlg4i2, dLG4I dlg4i3, kfyfeIs kfyfeis) {
        return xxxbs8.l844Z(Ag92vGOx1.f6rOkeW).l844Z(new TextAnnotatedStringElement(zmx3Uz2p, k9asaxlaz, cx6aSDZpW, dlg4i, i, Ads_z, i2, i3, list, dlg4i2, kfyfeis, dlg4i3));
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x02b6, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r4.NypfFTf(), java.lang.Integer.valueOf(r1)) == false) goto L145;
     */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ed A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l844Z(final Map map, final long j, final Object obj, final dLG4I dlg4i, final long j2, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        int i2;
        Object obj2;
        dLG4I dlg4i2;
        xxxBs8 xxxbs82;
        d1j8kzvbl v1apS;
        HZG6iE9 ucaxh;
        boolean Ads_z;
        Object obj3;
        boolean z2;
        List list;
        NXTPZLloP nXTPZLloP;
        DataModel_rDGEZzxE rdgezzxe;
        Object obj4;
        boolean z3;
        int i3;
        boolean Ads_z4;
        int i4;
        String str;
        nF7oh nf7oh;
        bcOBOeMNL bcoboemnl;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        map.getClass();
        dlg4i.getClass();
        a9wpCYS2.tGbU5au(-531541806);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS2.ADIKda(map) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS2.UgSSdblux(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            obj2 = obj;
            i2 |= a9wpCYS2.ADIKda(obj2) ? 256 : Token.CATCH;
        } else {
            obj2 = obj;
        }
        if ((i & 3072) == 0) {
            dlg4i2 = dlg4i;
            i2 |= a9wpCYS2.ADIKda(dlg4i2) ? 2048 : 1024;
        } else {
            dlg4i2 = dlg4i;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS2.UgSSdblux(j2) ? 16384 : 8192;
        }
        int i5 = i2 | 196608;
        int i6 = 0;
        if (a9wpCYS2.EdgpIq(i5 & 1, (i5 & 74899) != 74898)) {
            if (map.isEmpty()) {
                v1apS = a9wpCYS2.v1apS();
                if (v1apS == null) {
                    return;
                }
                final int i7 = 0;
                final Object obj5 = obj2;
                final dLG4I dlg4i3 = dlg4i2;
                ucaxh = new HZG6iE9() { // from class: xWnil
                    @Override // defpackage.HZG6iE9
                    public final Object invoke(Object obj6, Object obj7) {
                        int Ads_i8 = i7;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        int UI_i9 = i;
                        switch (Ads_i8) {
                            case 0:
                                ((Integer) obj7).getClass();
                                int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(UI_i9 | 1);
                                EffectDef_IbZHUkiv.l844Z(map, j, obj5, dlg4i3, j2, Ag92vGOx1.f6rOkeW, (PoseTrack_A9wpCYS) obj6, YjE2wtb2);
                                break;
                            case 1:
                                ((Integer) obj7).getClass();
                                int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(UI_i9 | 1);
                                EffectDef_IbZHUkiv.l844Z(map, j, obj5, dlg4i3, j2, Ag92vGOx1.f6rOkeW, (PoseTrack_A9wpCYS) obj6, YjE2wtb22);
                                break;
                            default:
                                ((Integer) obj7).getClass();
                                int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(UI_i9 | 1);
                                EffectDef_IbZHUkiv.l844Z(map, j, obj5, dlg4i3, j2, Ag92vGOx1.f6rOkeW, (PoseTrack_A9wpCYS) obj6, YjE2wtb23);
                                break;
                        }
                        return rHta768t;
                    }
                };
            } else {
                clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
                boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(BVWVeKmIb.ChGta(map.keySet()));
                Object NypfFTf = a9wpCYS2.NypfFTf();
                Object obj6 = FIgRr.f6rOkeW;
                if (HFMOOd6dn2 || NypfFTf == obj6) {
                    NypfFTf = BVWVeKmIb.ChGta(map.keySet());
                    a9wpCYS2.IlzY9q(NypfFTf);
                }
                List list2 = (List) NypfFTf;
                Object NypfFTf2 = a9wpCYS2.NypfFTf();
                if (NypfFTf2 == obj6) {
                    NypfFTf2 = H6OWkXZ5h.yzolvGg(0, a9wpCYS2);
                }
                DataModel_rDGEZzxE rdgezzxe2 = (DataModel_rDGEZzxE) NypfFTf2;
                int HFMOOd6dn3 = rdgezzxe2.HFMOOd6dn();
                String str2 = (String) ((HFMOOd6dn3 < 0 || HFMOOd6dn3 >= list2.size()) ? (String) BVWVeKmIb.K54fJgGL(list2) : list2.get(HFMOOd6dn3));
                NXTPZLloP nXTPZLloP2 = (NXTPZLloP) map.get(str2);
                if (nXTPZLloP2 == null) {
                    v1apS = a9wpCYS2.v1apS();
                    if (v1apS == null) {
                        return;
                    }
                    final int Ads_i8 = 1;
                    ucaxh = new HZG6iE9() { // from class: xWnil
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj62, Object obj7) {
                            int i82 = Ads_i8;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            int UI_i9 = i;
                            switch (i82) {
                                case 0:
                                    ((Integer) obj7).getClass();
                                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(UI_i9 | 1);
                                    EffectDef_IbZHUkiv.l844Z(map, j, obj, dlg4i, j2, Ag92vGOx1.f6rOkeW, (PoseTrack_A9wpCYS) obj62, YjE2wtb2);
                                    break;
                                case 1:
                                    ((Integer) obj7).getClass();
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(UI_i9 | 1);
                                    EffectDef_IbZHUkiv.l844Z(map, j, obj, dlg4i, j2, Ag92vGOx1.f6rOkeW, (PoseTrack_A9wpCYS) obj62, YjE2wtb22);
                                    break;
                                default:
                                    ((Integer) obj7).getClass();
                                    int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(UI_i9 | 1);
                                    EffectDef_IbZHUkiv.l844Z(map, j, obj, dlg4i, j2, Ag92vGOx1.f6rOkeW, (PoseTrack_A9wpCYS) obj62, YjE2wtb23);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                } else {
                    ArrayList arrayList = nXTPZLloP2.f6rOkeW;
                    if (arrayList.size() < 2) {
                        v1apS = a9wpCYS2.v1apS();
                        if (v1apS == null) {
                            return;
                        }
                        final int UI_i9 = 2;
                        ucaxh = new HZG6iE9() { // from class: xWnil
                            @Override // defpackage.HZG6iE9
                            public final Object invoke(Object obj62, Object obj7) {
                                int i82 = UI_i9;
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                int i92 = i;
                                switch (i82) {
                                    case 0:
                                        ((Integer) obj7).getClass();
                                        int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i92 | 1);
                                        EffectDef_IbZHUkiv.l844Z(map, j, obj, dlg4i, j2, Ag92vGOx1.f6rOkeW, (PoseTrack_A9wpCYS) obj62, YjE2wtb2);
                                        break;
                                    case 1:
                                        ((Integer) obj7).getClass();
                                        int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i92 | 1);
                                        EffectDef_IbZHUkiv.l844Z(map, j, obj, dlg4i, j2, Ag92vGOx1.f6rOkeW, (PoseTrack_A9wpCYS) obj62, YjE2wtb22);
                                        break;
                                    default:
                                        ((Integer) obj7).getClass();
                                        int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(i92 | 1);
                                        EffectDef_IbZHUkiv.l844Z(map, j, obj, dlg4i, j2, Ag92vGOx1.f6rOkeW, (PoseTrack_A9wpCYS) obj62, YjE2wtb23);
                                        break;
                                }
                                return rHta768t;
                            }
                        };
                    } else {
                        boolean HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(str2);
                        Object NypfFTf3 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn4 || NypfFTf3 == obj6) {
                            NypfFTf3 = H6OWkXZ5h.yzolvGg(-1, a9wpCYS2);
                        }
                        DataModel_rDGEZzxE rdgezzxe3 = (DataModel_rDGEZzxE) NypfFTf3;
                        boolean HFMOOd6dn5 = a9wpCYS2.HFMOOd6dn(str2);
                        Object NypfFTf4 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn5 || NypfFTf4 == obj6) {
                            ArrayList f6rOkeW2 = nXTPZLloP2.f6rOkeW();
                            if (!f6rOkeW2.isEmpty()) {
                                int size = f6rOkeW2.size();
                                int i10 = 0;
                                while (i10 < size) {
                                    Object obj7 = f6rOkeW2.get(i10);
                                    i10++;
                                    DzgBfVgY dzgBfVgY = (DzgBfVgY) obj7;
                                    if (dzgBfVgY.pCMOplmOO() || dzgBfVgY.l844Z()) {
                                        Ads_z = true;
                                        break;
                                    }
                                }
                            }
                            Ads_z = false;
                            NypfFTf4 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.valueOf(Ads_z));
                            a9wpCYS2.IlzY9q(NypfFTf4);
                        }
                        bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf4;
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = arrayList.size();
                        int i11 = 0;
                        while (i11 < size2) {
                            Object obj8 = arrayList.get(i11);
                            i11++;
                            int i12 = i6 + 1;
                            if (i6 < 0) {
                                oq9Xze3p.Je7HgT();
                                throw null;
                            }
                            NXTPZLloP nXTPZLloP3 = nXTPZLloP2;
                            FNAX0rFvI fNAX0rFvI = (FNAX0rFvI) obj8;
                            DataModel_rDGEZzxE rdgezzxe4 = rdgezzxe3;
                            DzgBfVgY dzgBfVgY2 = fNAX0rFvI.ezDzCv6;
                            if (dzgBfVgY2 != null) {
                                str = str2;
                                if (dzgBfVgY2.ETXmI(j) < 1) {
                                    bcoboemnl = bcoboemnl2;
                                    nf7oh = null;
                                    if (nf7oh == null) {
                                        arrayList2.add(nf7oh);
                                    }
                                    nXTPZLloP2 = nXTPZLloP3;
                                    rdgezzxe3 = rdgezzxe4;
                                    i6 = i12;
                                    str2 = str;
                                    bcoboemnl2 = bcoboemnl;
                                }
                            } else {
                                str = str2;
                            }
                            bcoboemnl = bcoboemnl2;
                            nf7oh = new nF7oh(fNAX0rFvI.f6rOkeW.ETXmI(j) / 255.0f, fNAX0rFvI.whjgU.ETXmI(j) / 255.0f, i6, fNAX0rFvI.ezDzCv6 != null);
                            if (nf7oh == null) {
                            }
                            nXTPZLloP2 = nXTPZLloP3;
                            rdgezzxe3 = rdgezzxe4;
                            i6 = i12;
                            str2 = str;
                            bcoboemnl2 = bcoboemnl;
                        }
                        NXTPZLloP nXTPZLloP4 = nXTPZLloP2;
                        DataModel_rDGEZzxE rdgezzxe5 = rdgezzxe3;
                        String str3 = str2;
                        bcOBOeMNL bcoboemnl3 = bcoboemnl2;
                        List pKfbhz1 = BVWVeKmIb.pKfbhz1(arrayList2, new Z7Ehm3(15));
                        Iterator it = pKfbhz1.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj3 = null;
                                break;
                            } else {
                                obj3 = it.next();
                                if (((nF7oh) obj3).f6rOkeW == rdgezzxe5.HFMOOd6dn()) {
                                    break;
                                }
                            }
                        }
                        nF7oh nf7oh2 = (nF7oh) obj3;
                        if (!arrayList.isEmpty()) {
                            int size3 = arrayList.size();
                            int i13 = 0;
                            while (i13 < size3) {
                                Object obj9 = arrayList.get(i13);
                                i13++;
                                DzgBfVgY dzgBfVgY3 = ((FNAX0rFvI) obj9).ezDzCv6;
                                if (dzgBfVgY3 != null && dzgBfVgY3 != null && dzgBfVgY3.ETXmI(j) < 1) {
                                    z2 = true;
                                    break;
                                }
                            }
                        }
                        z2 = false;
                        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                        xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                        uTZMx f6rOkeW3 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
                        int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux2);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW3);
                        PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg);
                        PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS2.w1oFEcp8) {
                            list = list2;
                        } else {
                            list = list2;
                        }
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
                        PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
                        xxxBs8 UgSSdblux3 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                        boolean z5 = z2;
                        wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS2, 6);
                        clnTCv2M clntcv2m2 = clntcv2m;
                        int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux3);
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW4);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
                        }
                        Iterator qLct9R1Ik = v9PYFr2V.qLct9R1Ik(a9wpCYS2, hnbcH2, b4nhmkOZi4, 2066180156, list);
                        int i14 = 0;
                        while (qLct9R1Ik.hasNext()) {
                            Object next = qLct9R1Ik.next();
                            int i15 = i14 + 1;
                            if (i14 < 0) {
                                oq9Xze3p.Je7HgT();
                                throw null;
                            }
                            String str4 = (String) next;
                            clnTCv2M clntcv2m3 = clntcv2m2;
                            String hI510bb = clntcv2m3.hI510bb(str4);
                            long JDp16 = JDp16(str4);
                            boolean z6 = i14 == rdgezzxe2.HFMOOd6dn();
                            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
                            boolean l844Z2 = a9wpCYS2.l844Z(i14);
                            Object NypfFTf5 = a9wpCYS2.NypfFTf();
                            if (l844Z2 || NypfFTf5 == obj6) {
                                i4 = 0;
                                NypfFTf5 = new Xojq2qhB(i14, rdgezzxe2, i4);
                                a9wpCYS2.IlzY9q(NypfFTf5);
                            } else {
                                i4 = 0;
                            }
                            PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS2;
                            ezDzCv6(hI510bb, JDp16, z6, (OeH2scV0n) NypfFTf5, layoutWeightElement, a9wpCYS3, 0);
                            a9wpCYS2 = a9wpCYS3;
                            i14 = i15;
                            clntcv2m2 = clntcv2m3;
                            nXTPZLloP4 = nXTPZLloP4;
                            rdgezzxe2 = rdgezzxe2;
                        }
                        NXTPZLloP nXTPZLloP5 = nXTPZLloP4;
                        clnTCv2M clntcv2m4 = clntcv2m2;
                        a9wpCYS2.VqSO4Lt(false);
                        a9wpCYS2.VqSO4Lt(true);
                        long JDp162 = JDp16(str3);
                        int HFMOOd6dn6 = rdgezzxe5.HFMOOd6dn();
                        boolean HFMOOd6dn7 = a9wpCYS2.HFMOOd6dn(rdgezzxe5);
                        Object NypfFTf6 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn7 || NypfFTf6 == obj6) {
                            NypfFTf6 = new fOPxr3O(rdgezzxe5, 0);
                            a9wpCYS2.IlzY9q(NypfFTf6);
                        }
                        int i16 = (i5 << 6) & 7168;
                        PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS2;
                        ul9uLJUM(nXTPZLloP5, pKfbhz1, JDp162, j, HFMOOd6dn6, (dLG4I) NypfFTf6, a9wpCYS4, i16);
                        xxxBs8 UgSSdblux4 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                        Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
                        wf0ukyY f6rOkeW5 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ, a9wpCYS4, 54);
                        int hashCode3 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
                        SLvc5Mh yzolvGg3 = a9wpCYS4.yzolvGg();
                        xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, UgSSdblux4);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                        a9wpCYS4.WfEYtijf();
                        if (a9wpCYS4.w1oFEcp8) {
                            a9wpCYS4.ETXmI(kJ6awnFR52);
                        } else {
                            a9wpCYS4.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.UgSSdblux;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi5, f6rOkeW5);
                        PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.l844Z;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi6, yzolvGg3);
                        PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode3))) {
                            v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS4, hashCode3, b4nhmkOZi7);
                        }
                        PoseTrack_B4nhmkOZi b4nhmkOZi8 = aeKBw8qF.ul9uLJUM;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi8, hnbcH3);
                        PoseTrack_SOH0xex.whjgU(nf7oh2 != null ? clntcv2m4.mIcXH(Math.round(nf7oh2.whjgU * 255.0f), Math.round(nf7oh2.ezDzCv6 * 255.0f)) : z5 ? clntcv2m4.wlyTGo() : clntcv2m4.bZnQgG(), new LayoutWeightElement(1.0f, true), nf7oh2 != null ? XcKdE5p6S.jFnKp : XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24576, 0, 262120);
                        if (nf7oh2 == null || !nf7oh2.ul9uLJUM) {
                            nXTPZLloP = nXTPZLloP5;
                            rdgezzxe = rdgezzxe5;
                            obj4 = obj6;
                            z3 = false;
                            i3 = 32;
                            a9wpCYS.rinpGNjq6(-2061022687);
                        } else {
                            a9wpCYS.rinpGNjq6(-2054635075);
                            String m6jMRFPv6 = clntcv2m4.m6jMRFPv6();
                            long j3 = XcKdE5p6S.efpUr;
                            boolean ADIKda2 = a9wpCYS.ADIKda(nXTPZLloP5) | a9wpCYS.HFMOOd6dn(nf7oh2);
                            i3 = 32;
                            rdgezzxe = rdgezzxe5;
                            boolean HFMOOd6dn8 = ADIKda2 | ((i5 & Token.DOT) == 32) | a9wpCYS.HFMOOd6dn(rdgezzxe);
                            Object NypfFTf7 = a9wpCYS.NypfFTf();
                            obj4 = obj6;
                            if (HFMOOd6dn8 || NypfFTf7 == obj4) {
                                TW4UCHG6 tw4uchg6 = new TW4UCHG6(nXTPZLloP5, nf7oh2, j, rdgezzxe);
                                nXTPZLloP = nXTPZLloP5;
                                a9wpCYS.IlzY9q(tw4uchg6);
                                NypfFTf7 = tw4uchg6;
                            } else {
                                nXTPZLloP = nXTPZLloP5;
                            }
                            wZgCypW(m6jMRFPv6, j3, (OeH2scV0n) NypfFTf7, a9wpCYS, 48);
                            z3 = false;
                        }
                        a9wpCYS.VqSO4Lt(z3);
                        String IA2DUy = clntcv2m4.IA2DUy();
                        long j4 = XcKdE5p6S.IexGxNR;
                        boolean ADIKda3 = a9wpCYS.ADIKda(nXTPZLloP) | ((i5 & Token.DOT) == i3 ? true : z3) | a9wpCYS.HFMOOd6dn(rdgezzxe);
                        Object NypfFTf8 = a9wpCYS.NypfFTf();
                        if (ADIKda3 || NypfFTf8 == obj4) {
                            FtJvpu ftJvpu = new FtJvpu(nXTPZLloP, j, rdgezzxe, 0);
                            a9wpCYS.IlzY9q(ftJvpu);
                            NypfFTf8 = ftJvpu;
                        }
                        wZgCypW(IA2DUy, j4, (OeH2scV0n) NypfFTf8, a9wpCYS, 48);
                        a9wpCYS.VqSO4Lt(true);
                        xxxBs8 UgSSdblux5 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                        boolean HFMOOd6dn9 = a9wpCYS.HFMOOd6dn(bcoboemnl3);
                        Object NypfFTf9 = a9wpCYS.NypfFTf();
                        if (HFMOOd6dn9 || NypfFTf9 == obj4) {
                            NypfFTf9 = new br8pDS(bcoboemnl3, 7);
                            a9wpCYS.IlzY9q(NypfFTf9);
                        }
                        xxxBs8 HFMOOd6dn10 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(UgSSdblux5, false, null, null, (OeH2scV0n) NypfFTf9, 15);
                        wf0ukyY f6rOkeW6 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, rn7KVJ, a9wpCYS, 48);
                        int hashCode4 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                        SLvc5Mh yzolvGg4 = a9wpCYS.yzolvGg();
                        xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, HFMOOd6dn10);
                        a9wpCYS.WfEYtijf();
                        if (a9wpCYS.w1oFEcp8) {
                            a9wpCYS.ETXmI(kJ6awnFR52);
                        } else {
                            a9wpCYS.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi5, f6rOkeW6);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi6, yzolvGg4);
                        if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode4))) {
                            v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS, hashCode4, b4nhmkOZi7);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi8, hnbcH4);
                        PoseTrack_SOH0xex.whjgU((((Boolean) bcoboemnl3.getValue()).booleanValue() ? "▾ " : "▸ ").concat(clntcv2m4.hI510bb(str3)), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
                        a9wpCYS2 = a9wpCYS;
                        a9wpCYS2.VqSO4Lt(true);
                        if (((Boolean) bcoboemnl3.getValue()).booleanValue()) {
                            a9wpCYS2.rinpGNjq6(-1267003353);
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it2 = pKfbhz1.iterator();
                            while (it2.hasNext()) {
                                FNAX0rFvI fNAX0rFvI2 = (FNAX0rFvI) arrayList.get(((nF7oh) it2.next()).f6rOkeW);
                                kD6XDyk.rinpGNjq6(oq9Xze3p.w1oFEcp8(fNAX0rFvI2.f6rOkeW, fNAX0rFvI2.whjgU), arrayList3);
                            }
                            Ads_z4 = false;
                            EffectDef_rFNUJbAal.ul9uLJUM(arrayList3, obj, dlg4i, j, j2, null, 0, null, a9wpCYS2, ((i5 >> 3) & 1008) | i16 | (i5 & 57344), 224);
                            a9wpCYS2 = a9wpCYS2;
                        } else {
                            Ads_z4 = false;
                            a9wpCYS2.rinpGNjq6(-1274283610);
                        }
                        a9wpCYS2.VqSO4Lt(Ads_z4);
                        a9wpCYS2.VqSO4Lt(true);
                        xxxbs82 = ag92vGOx1;
                    }
                }
            }
            v1apS.ul9uLJUM = ucaxh;
        }
        a9wpCYS2.VIhQS3();
        xxxbs82 = xxxbs8;
        v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            ucaxh = new uCAxH(map, j, obj, dlg4i, j2, xxxbs82, i);
            v1apS.ul9uLJUM = ucaxh;
        }
    }

    public static n2Qi1rp lfEweIeJ(j7r8eGMa2 j7r8egma2, Uyu850x6 uyu850x6) {
        float[] fArr = j7r8egma2.ezDzCv6;
        boolean Ads_z = false;
        boolean z2 = false;
        for (int i = 0; i < fArr.length; i += 2) {
            float[] whjgU2 = j7r8egma2.f6rOkeW.whjgU(fArr[i], fArr[i + 1]);
            float f6rOkeW2 = uyu850x6.f6rOkeW(whjgU2);
            float bZnQgG = bZnQgG(whjgU2);
            if (f6rOkeW2 > bZnQgG) {
                Ads_z = true;
            } else if (f6rOkeW2 < (-bZnQgG)) {
                z2 = true;
            }
        }
        return (Ads_z && z2) ? n2Qi1rp.ETXmI : Ads_z ? n2Qi1rp.AAWjF6fH : z2 ? n2Qi1rp.QVd7WzeM : n2Qi1rp.ADIKda;
    }

    public static PUehrk nATouEU(uJBfz2bD ujbfz2bd, int i) {
        if (i > 24) {
            throw new keeKZkM(XD4qzL8.wZgCypW, "descriptor nested too deep");
        }
        ujbfz2bd.nccOKIk2y();
        String udFZ2CUi = udFZ2CUi(ujbfz2bd);
        int Nz1TwXGk = Nz1TwXGk(ujbfz2bd, 8L);
        LinkedHashMap linkedHashMap = new LinkedHashMap(Nz1TwXGk <= 64 ? Nz1TwXGk : 64);
        for (int i2 = 0; i2 < Nz1TwXGk; i2++) {
            linkedHashMap.put(udFZ2CUi(ujbfz2bd), tbvUv(ujbfz2bd, ujbfz2bd.f6rOkeW(), i + 1));
        }
        return new PUehrk(udFZ2CUi, linkedHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static WDlSSn nRQYckxJL(float[] fArr, float f, float f2, float f3, float f4, float f5) {
        char c;
        char c2;
        char c3;
        double d;
        char c4;
        int i;
        int i2;
        int i3;
        float[] fArr2;
        int i4;
        double d2;
        double d3;
        fArr.getClass();
        if (fArr.length < 16) {
            i2 = 1;
            c4 = '\f';
            i3 = 0;
            fArr2 = null;
            c = 7;
            c2 = '\r';
            c3 = 5;
            d = 0.0d;
            i = 2;
        } else {
            double d4 = fArr[0];
            c = 7;
            c2 = '\r';
            c3 = 5;
            double d5 = fArr[4];
            d = 0.0d;
            double d6 = fArr[12];
            c4 = '\f';
            i = 2;
            double d7 = fArr[1];
            i2 = 1;
            double d8 = fArr[5];
            i3 = 0;
            double Ads_d9 = fArr[13];
            double Graphics_d10 = fArr[3];
            double UI_d11 = fArr[7];
            double d12 = fArr[15];
            double d13 = (d7 * UI_d11) - (d8 * Graphics_d10);
            double f6rOkeW2 = (d6 * d13) + (lwH0w.f6rOkeW(Ads_d9, UI_d11, d8 * d12, d4) - (((d7 * d12) - (Ads_d9 * Graphics_d10)) * d5));
            double sqrt = Math.sqrt((d12 * d12) + (Ads_d9 * Ads_d9) + (d6 * d6)) * Math.sqrt((UI_d11 * UI_d11) + (d8 * d8) + (d5 * d5)) * Math.sqrt((Graphics_d10 * Graphics_d10) + (d7 * d7) + (d4 * d4));
            if (Math.abs(f6rOkeW2) <= Double.MAX_VALUE && sqrt > 0.0d && Math.abs(f6rOkeW2) >= sqrt * 1.0E-5d) {
                double d14 = d13 / f6rOkeW2;
                double d15 = (-((d4 * UI_d11) - (d5 * Graphics_d10))) / f6rOkeW2;
                double whjgU2 = H6OWkXZ5h.whjgU(d5, d7, d4 * d8, f6rOkeW2);
                double tan = (f4 / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d)));
                double d16 = d14 * 2.0d * tan;
                double d17 = d15 * 2.0d * tan;
                double d18 = ((whjgU2 - d14) - d15) * tan;
                if (Math.abs(d16) <= Double.MAX_VALUE && Math.abs(d17) <= Double.MAX_VALUE && Math.abs(d18) <= Double.MAX_VALUE) {
                    fArr2 = new float[]{(float) d16, (float) d17, (float) d18};
                }
            }
            fArr2 = null;
        }
        if (fArr2 != null) {
            float M2b6zB = M2b6zB(f2, f3, f5);
            float f6 = 0.12f * f4 * f5;
            float UI_f7 = TimelineKeyframeEngine.ezDzCv6;
            if (M2b6zB > TimelineKeyframeEngine.ezDzCv6 && f6 > TimelineKeyframeEngine.ezDzCv6) {
                float OR3ZV9Ue = OR3ZV9Ue(f, f4);
                float f8 = Float.MAX_VALUE;
                int i5 = i3;
                int i6 = i5;
                for (int i7 = 4; i5 < i7; i7 = 4) {
                    if (i5 != i2) {
                        i4 = i;
                        if (i5 != i4) {
                            d2 = d;
                            double d19 = i5 < i4 ? d : 1.0d;
                            float Ads_f9 = f8;
                            int Ads_i8 = i5;
                            double d20 = (fArr[4] * d19) + (fArr[i3] * d2) + fArr[c4];
                            double d21 = (fArr[c3] * d19) + (fArr[1] * d2) + fArr[c2];
                            d3 = (fArr[c] * d19) + (fArr[3] * d2) + fArr[15];
                            if (d3 > 1.0E-4d) {
                                f8 = Ads_f9;
                                i6 = 1;
                                i = 2;
                                i2 = 1;
                            } else {
                                i2 = 1;
                                i = 2;
                                float f10 = (fArr2[1] * ((float) (((d21 / d3) * 0.5d) + 0.5d))) + (fArr2[i3] * ((float) (((d20 / d3) * 0.5d) + 0.5d))) + fArr2[2];
                                if (f10 < OR3ZV9Ue) {
                                }
                                float tGbU5au = tGbU5au(f10, OR3ZV9Ue, M2b6zB, f6);
                                float f11 = tGbU5au < Ads_f9 ? tGbU5au : Ads_f9;
                                if (tGbU5au > UI_f7) {
                                    UI_f7 = tGbU5au;
                                }
                                f8 = f11;
                            }
                            i5 = Ads_i8 + 1;
                        }
                    } else {
                        i4 = i;
                    }
                    d2 = 1.0d;
                    if (i5 < i4) {
                    }
                    float f92 = f8;
                    int i82 = i5;
                    double d202 = (fArr[4] * d19) + (fArr[i3] * d2) + fArr[c4];
                    double d212 = (fArr[c3] * d19) + (fArr[1] * d2) + fArr[c2];
                    d3 = (fArr[c] * d19) + (fArr[3] * d2) + fArr[15];
                    if (d3 > 1.0E-4d) {
                    }
                    i5 = i82 + 1;
                }
                if (i6 != 0) {
                    return new WDlSSn(fArr2, OR3ZV9Ue, M2b6zB, f6, f6);
                }
                if (UI_f7 >= 0.5f) {
                    return new WDlSSn(fArr2, OR3ZV9Ue, M2b6zB, f6, UI_f7);
                }
            }
        }
        return null;
    }

    public static Graphics_hp nccOKIk2y(ArrayList arrayList, int[] iArr) {
        j7r8eGMa2 j7r8egma2;
        int i;
        int i2;
        int i3;
        ArrayList arrayList2 = arrayList;
        Graphics_hp hpVar = null;
        if (arrayList2.isEmpty()) {
            return null;
        }
        int size = arrayList2.size();
        int i4 = Integer.MAX_VALUE;
        j7r8eGMa2 j7r8egma22 = null;
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList2.get(i5);
            i5++;
            j7r8eGMa2 j7r8egma23 = (j7r8eGMa2) obj;
            int size2 = arrayList2.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size2) {
                Object obj2 = arrayList2.get(i7);
                i7++;
                j7r8eGMa2 j7r8egma24 = (j7r8eGMa2) obj2;
                if (j7r8egma24 != j7r8egma23 && j7r8egma24.f6rOkeW.HFMOOd6dn && lfEweIeJ(j7r8egma24, j7r8egma23.f6rOkeW) == n2Qi1rp.ETXmI) {
                    i6++;
                }
            }
            if (i6 >= i4) {
                if (i6 == i4) {
                    int Ads_i8 = j7r8egma23.f6rOkeW.whjgU;
                    j7r8egma22.getClass();
                    if (Ads_i8 < j7r8egma22.f6rOkeW.whjgU) {
                    }
                }
            }
            j7r8egma22 = j7r8egma23;
            i4 = i6;
        }
        j7r8egma22.getClass();
        Uyu850x6 uyu850x6 = j7r8egma22.f6rOkeW;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(j7r8egma22);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int size3 = arrayList2.size();
        int UI_i9 = 0;
        while (UI_i9 < size3) {
            Object obj3 = arrayList2.get(UI_i9);
            UI_i9++;
            j7r8eGMa2 j7r8egma25 = (j7r8eGMa2) obj3;
            if (j7r8egma25 != j7r8egma22) {
                n2Qi1rp lfEweIeJ = lfEweIeJ(j7r8egma25, uyu850x6);
                List list = j7r8egma25.whjgU;
                float[] fArr = j7r8egma25.ezDzCv6;
                Graphics_hp hpVar2 = hpVar;
                Uyu850x6 uyu850x62 = j7r8egma25.f6rOkeW;
                int ordinal = lfEweIeJ.ordinal();
                if (ordinal == 0) {
                    arrayList3.add(j7r8egma25);
                } else if (ordinal == 1) {
                    arrayList4.add(j7r8egma25);
                } else if (ordinal == 2) {
                    arrayList5.add(j7r8egma25);
                } else {
                    if (ordinal != 3) {
                        Analytics_hLre3N.ADIKda();
                        return hpVar2;
                    }
                    if (!uyu850x62.HFMOOd6dn || iArr[0] <= 0) {
                        j7r8egma2 = j7r8egma22;
                        i = size3;
                        i2 = UI_i9;
                        int length = fArr.length / 2;
                        float f = 0.0f;
                        float f2 = 0.0f;
                        for (int i10 = 0; i10 < length; i10++) {
                            int i11 = i10 * 2;
                            f += fArr[i11];
                            f2 += fArr[i11 + 1];
                        }
                        float f3 = length;
                        float f6rOkeW2 = uyu850x6.f6rOkeW(uyu850x62.whjgU(f / f3, f2 / f3));
                        n2Qi1rp n2qi1rp = n2Qi1rp.AAWjF6fH;
                        if ((f6rOkeW2 >= TimelineKeyframeEngine.ezDzCv6 ? n2qi1rp : n2Qi1rp.QVd7WzeM) == n2qi1rp) {
                            arrayList4.add(j7r8egma25);
                        } else {
                            arrayList5.add(j7r8egma25);
                        }
                    } else {
                        float[] fArr2 = uyu850x6.pCMOplmOO;
                        float f4 = fArr2[0];
                        float[] fArr3 = uyu850x62.ul9uLJUM;
                        float f5 = fArr3[0] * f4;
                        float f6 = fArr2[1];
                        float UI_f7 = (fArr3[1] * f6) + f5;
                        float f8 = fArr2[2];
                        float Ads_f9 = (fArr3[2] * f8) + UI_f7;
                        float[] fArr4 = uyu850x62.l844Z;
                        float f10 = (fArr4[2] * f8) + (fArr4[1] * f6) + (fArr4[0] * f4);
                        float[] fArr5 = uyu850x62.ezDzCv6;
                        float f11 = ((f8 * fArr5[2]) + ((f6 * fArr5[1]) + (f4 * fArr5[0]))) - uyu850x6.ADIKda;
                        J9QzZ j9QzZ = new J9QzZ(Ads_f9, f10, f11);
                        float[] WfEYtijf = EffectDef_wMIEmhTEE.WfEYtijf(fArr, j9QzZ);
                        j7r8egma2 = j7r8egma22;
                        i = size3;
                        i2 = UI_i9;
                        float[] WfEYtijf2 = EffectDef_wMIEmhTEE.WfEYtijf(fArr, new J9QzZ(-Ads_f9, -f10, -f11));
                        if (EffectDef_wMIEmhTEE.tGbU5au(WfEYtijf) >= 0.25f) {
                            arrayList4.add(new j7r8eGMa2(uyu850x62, BVWVeKmIb.Iae6nVod2(list, j9QzZ), WfEYtijf));
                            i3 = 1;
                        } else {
                            i3 = 0;
                        }
                        if (EffectDef_wMIEmhTEE.tGbU5au(WfEYtijf2) >= 0.25f) {
                            arrayList5.add(new j7r8eGMa2(uyu850x62, BVWVeKmIb.Iae6nVod2(list, new J9QzZ(-Ads_f9, -f10, -f11)), WfEYtijf2));
                            i3++;
                        }
                        int i12 = iArr[0];
                        int i13 = i3 - 1;
                        if (i13 < 0) {
                            i13 = 0;
                        }
                        iArr[0] = i12 - i13;
                    }
                    arrayList2 = arrayList;
                    hpVar = hpVar2;
                    j7r8egma22 = j7r8egma2;
                    size3 = i;
                    UI_i9 = i2;
                }
                arrayList2 = arrayList;
                hpVar = hpVar2;
            } else {
                arrayList2 = arrayList;
            }
        }
        if (arrayList3.size() > 1) {
            ZX2rm3VDs.CaRhJh1(arrayList3, new H6eEapd(23));
        }
        return new Graphics_hp(uyu850x6, arrayList3, nccOKIk2y(arrayList4, iArr), nccOKIk2y(arrayList5, iArr), 5);
    }

    public static final PKZt48 nxY6Wnl() {
        PKZt48 pKZt48 = QVd7WzeM;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.MoreHoriz", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(6.0f, 10.0f);
        HFMOOd6dn2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.ETXmI(-0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(18.0f, 10.0f);
        HFMOOd6dn2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.ETXmI(-0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(12.0f, 10.0f);
        HFMOOd6dn2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.ETXmI(-0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        QVd7WzeM = whjgU2;
        return whjgU2;
    }

    public static Uyu850x6 oi1me3gJ(String str, int i, m9fuUr m9fuur, float f, float f2, boolean Ads_z) {
        str.getClass();
        m9fuur.getClass();
        return CaRhJh1(str, i, m9fuur, m9fuur.HFMOOd6dn * f, m9fuur.pCMOplmOO * f2, new float[]{TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, TimelineKeyframeEngine.ezDzCv6, f, f2, TimelineKeyframeEngine.ezDzCv6, f2}, Ads_z);
    }

    public static final void pCMOplmOO(List list, Object obj, dLG4I dlg4i, long j, long j2, LinkedHashMap linkedHashMap, String str, PoseTrack_A9wpCYS a9wpCYS) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (EffectDef_kpF3wsvz.efpUr(linkedHashMap.get(((DzgBfVgY) obj2).getKey()), str)) {
                arrayList.add(obj2);
            }
        }
        EffectDef_rFNUJbAal.ul9uLJUM(arrayList, obj, dlg4i, j, j2, null, 0, null, a9wpCYS, 0, 224);
    }

    public static final Rect qLct9R1Ik(fFCP1 ffcp1, View view, View view2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        view2.getLocationOnScreen(iArr2);
        WQHbpS HFMOOd6dn2 = EffectDef_t4.HFMOOd6dn(((PoseTrack_tDRM0D) ffcp1).ezDzCv6);
        G47j96X AAWjF6fH2 = HFMOOd6dn2 != null ? EffectDef_t4.AAWjF6fH(HFMOOd6dn2) : null;
        if (AAWjF6fH2 == null) {
            return null;
        }
        int i = (int) AAWjF6fH2.f6rOkeW;
        int i2 = iArr[0];
        int i3 = iArr2[0];
        int i4 = (int) AAWjF6fH2.whjgU;
        int i5 = iArr[1];
        int i6 = iArr2[1];
        return new Rect((i + i2) - i3, (i4 + i5) - i6, (((int) AAWjF6fH2.ezDzCv6) + i2) - i3, (((int) AAWjF6fH2.ul9uLJUM) + i5) - i6);
    }

    public static void rDKpR1(Object obj, String str) {
        if (obj != null) {
            return;
        }
        Analytics_hLre3N.HFMOOd6dn(str);
    }

    public static final int rGxYDgGQl(JA4Hu jA4Hu, long j, KDFtU kDFtU) {
        long udFZ2CUi;
        int DeqBrqJkz;
        Op8KtroR ul9uLJUM2 = jA4Hu.ul9uLJUM();
        if (ul9uLJUM2 != null) {
            k7lr2I k7lr2i = ul9uLJUM2.f6rOkeW.whjgU;
            HCC68jVF ezDzCv62 = jA4Hu.ezDzCv6();
            if (ezDzCv62 != null && (DeqBrqJkz = DeqBrqJkz(k7lr2i, (udFZ2CUi = ezDzCv62.udFZ2CUi(j)), kDFtU)) != -1) {
                return k7lr2i.HFMOOd6dn(GXIrryl0.whjgU((k7lr2i.whjgU(DeqBrqJkz) + k7lr2i.UgSSdblux(DeqBrqJkz)) / 2.0f, udFZ2CUi, 1));
            }
        }
        return -1;
    }

    public static final float[] rinpGNjq6(m9fuUr m9fuur, float f, float f2) {
        return Graphics_yhKfRoIU.OOSfM96gc(m9fuur.AAWjF6fH, m9fuur.QVd7WzeM, m9fuur.l844Z, f, f2, TimelineKeyframeEngine.ezDzCv6);
    }

    public static final View rj2oTU(WPeoRG wPeoRG) {
        UI_k8uVWV89Z k8uvwv89z = EffectDef_ts0.tGbU5au(wPeoRG.ADIKda).v1apS;
        View interopView = k8uvwv89z != null ? k8uvwv89z.getInteropView() : null;
        if (interopView != null) {
            return interopView;
        }
        Analytics_xd5R7wH.UgSSdblux("Could not fetch interop view");
        return null;
    }

    public static float tGbU5au(float f, float f2, float f3, float f4) {
        return Math.min(Math.abs(f2 - Math.max(f, TimelineKeyframeEngine.ezDzCv6)) * f3, f4);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01b7, code lost:
    
        if (r10.equals("Pth ") != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01c7, code lost:
    
        if (r10.equals("Objc") != false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01d6, code lost:
    
        return nATouEU(r9, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01d0, code lost:
    
        if (r10.equals("GlbO") != false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x01b9, code lost:
    
        r9.qLct9R1Ik(r9.kYyJL6z());
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01dd, code lost:
    
        if (r10.equals("GlbC") != false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x01c0, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x001b, code lost:
    
        if (r10.equals("type") != false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x01df, code lost:
    
        r9.nccOKIk2y();
        udFZ2CUi(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x01e5, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x013b, code lost:
    
        if (r10.equals("alis") != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        if (r10.equals("tdta") != false) goto L90;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static BHBDtQ tbvUv(uJBfz2bD ujbfz2bd, String str, int i) {
        int hashCode = str.hashCode();
        XD4qzL8 xD4qzL8 = XD4qzL8.wZgCypW;
        xSmbQ xsmbq = xSmbQ.f6rOkeW;
        switch (hashCode) {
            case 2222054:
                break;
            case 2222066:
                break;
            case 2451052:
                break;
            case 2498012:
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    return new SADfyiTh(ujbfz2bd.nccOKIk2y());
                }
                throw new keeKZkM(xD4qzL8, H6OWkXZ5h.VqSO4Lt("descriptor type '", str, "' not understood"));
            case 2640223:
                if (str.equals("UnFl")) {
                    ujbfz2bd.f6rOkeW();
                    ujbfz2bd.qLct9R1Ik(Nz1TwXGk(ujbfz2bd, 8L) * 8);
                    return xsmbq;
                }
                throw new keeKZkM(xD4qzL8, H6OWkXZ5h.VqSO4Lt("descriptor type '", str, "' not understood"));
            case 2641611:
                if (str.equals("UntF")) {
                    return new JjPImdJ(ujbfz2bd.f6rOkeW(), Double.longBitsToDouble((ujbfz2bd.kYyJL6z() << 32) | ujbfz2bd.kYyJL6z()));
                }
                throw new keeKZkM(xD4qzL8, H6OWkXZ5h.VqSO4Lt("descriptor type '", str, "' not understood"));
            case 2668285:
                if (str.equals("VlLs")) {
                    int Nz1TwXGk = Nz1TwXGk(ujbfz2bd, 4L);
                    ArrayList arrayList = new ArrayList(Nz1TwXGk);
                    for (int i2 = 0; i2 < Nz1TwXGk; i2++) {
                        arrayList.add(tbvUv(ujbfz2bd, ujbfz2bd.f6rOkeW(), i + 1));
                    }
                    return new bS7MX(arrayList);
                }
                throw new keeKZkM(xD4qzL8, H6OWkXZ5h.VqSO4Lt("descriptor type '", str, "' not understood"));
            case 2996885:
                break;
            case 3029738:
                if (str.equals("bool")) {
                    return new h2avJVgnG(ujbfz2bd.u7AVZt5() != 0);
                }
                throw new keeKZkM(xD4qzL8, H6OWkXZ5h.VqSO4Lt("descriptor type '", str, "' not understood"));
            case 3059471:
                if (str.equals("comp")) {
                    return new icvMA((ujbfz2bd.kYyJL6z() << 32) | ujbfz2bd.kYyJL6z());
                }
                throw new keeKZkM(xD4qzL8, H6OWkXZ5h.VqSO4Lt("descriptor type '", str, "' not understood"));
            case 3089496:
                if (str.equals("doub")) {
                    return new icvMA(Double.longBitsToDouble((ujbfz2bd.kYyJL6z() << 32) | ujbfz2bd.kYyJL6z()));
                }
                throw new keeKZkM(xD4qzL8, H6OWkXZ5h.VqSO4Lt("descriptor type '", str, "' not understood"));
            case 3118337:
                if (str.equals("enum")) {
                    return new EjrQgUr(udFZ2CUi(ujbfz2bd), udFZ2CUi(ujbfz2bd));
                }
                throw new keeKZkM(xD4qzL8, H6OWkXZ5h.VqSO4Lt("descriptor type '", str, "' not understood"));
            case 3327612:
                if (str.equals("long")) {
                    return new icvMA(ujbfz2bd.ul9uLJUM());
                }
                throw new keeKZkM(xD4qzL8, H6OWkXZ5h.VqSO4Lt("descriptor type '", str, "' not understood"));
            case 3404297:
                if (str.equals("obj ")) {
                    int Nz1TwXGk2 = Nz1TwXGk(ujbfz2bd, 4L);
                    for (int i3 = 0; i3 < Nz1TwXGk2; i3++) {
                        String f6rOkeW2 = ujbfz2bd.f6rOkeW();
                        switch (f6rOkeW2.hashCode()) {
                            case 2103465:
                                if (!f6rOkeW2.equals("Clss")) {
                                    throw new keeKZkM(xD4qzL8, H6OWkXZ5h.VqSO4Lt("reference form '", f6rOkeW2, "' not understood"));
                                }
                                ujbfz2bd.nccOKIk2y();
                                udFZ2CUi(ujbfz2bd);
                                continue;
                            case 2164782:
                                if (!f6rOkeW2.equals("Enmr")) {
                                    throw new keeKZkM(xD4qzL8, H6OWkXZ5h.VqSO4Lt("reference form '", f6rOkeW2, "' not understood"));
                                }
                                ujbfz2bd.nccOKIk2y();
                                udFZ2CUi(ujbfz2bd);
                                udFZ2CUi(ujbfz2bd);
                                udFZ2CUi(ujbfz2bd);
                                continue;
                            case 2274369:
                                if (!f6rOkeW2.equals("Idnt")) {
                                    throw new keeKZkM(xD4qzL8, H6OWkXZ5h.VqSO4Lt("reference form '", f6rOkeW2, "' not understood"));
                                }
                                break;
                            case 3236985:
                                if (!f6rOkeW2.equals("indx")) {
                                    throw new keeKZkM(xD4qzL8, H6OWkXZ5h.VqSO4Lt("reference form '", f6rOkeW2, "' not understood"));
                                }
                                break;
                            case 3373707:
                                if (!f6rOkeW2.equals("name")) {
                                    throw new keeKZkM(xD4qzL8, H6OWkXZ5h.VqSO4Lt("reference form '", f6rOkeW2, "' not understood"));
                                }
                                ujbfz2bd.nccOKIk2y();
                                udFZ2CUi(ujbfz2bd);
                                ujbfz2bd.nccOKIk2y();
                                continue;
                            case 3449699:
                                if (!f6rOkeW2.equals("prop")) {
                                    throw new keeKZkM(xD4qzL8, H6OWkXZ5h.VqSO4Lt("reference form '", f6rOkeW2, "' not understood"));
                                }
                                ujbfz2bd.nccOKIk2y();
                                udFZ2CUi(ujbfz2bd);
                                udFZ2CUi(ujbfz2bd);
                                continue;
                            case 3496684:
                                if (!f6rOkeW2.equals("rele")) {
                                    throw new keeKZkM(xD4qzL8, H6OWkXZ5h.VqSO4Lt("reference form '", f6rOkeW2, "' not understood"));
                                }
                                ujbfz2bd.nccOKIk2y();
                                udFZ2CUi(ujbfz2bd);
                                ujbfz2bd.kYyJL6z();
                                continue;
                            default:
                                throw new keeKZkM(xD4qzL8, H6OWkXZ5h.VqSO4Lt("reference form '", f6rOkeW2, "' not understood"));
                        }
                        ujbfz2bd.kYyJL6z();
                    }
                    return xsmbq;
                }
                throw new keeKZkM(xD4qzL8, H6OWkXZ5h.VqSO4Lt("descriptor type '", str, "' not understood"));
            case 3555549:
                break;
            case 3575610:
                break;
            default:
                throw new keeKZkM(xD4qzL8, H6OWkXZ5h.VqSO4Lt("descriptor type '", str, "' not understood"));
        }
    }

    public static String u7AVZt5(boolean Ads_z) {
        return cJndfciT.VqSO4Lt(Ads_z ? "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nuniform samplerExternalOES uTexture;" : "precision mediump float;\nuniform sampler2D uTexture;", "\n        uniform sampler2D uBackdrop;\n        uniform float uAlpha;\n        uniform float uStrength;\n        uniform int uMode;\n        uniform vec2 uTargetSize;\n        varying vec2 vTex;\n        \n        uniform sampler2D uLayerMask;\n        uniform float uUseLayerMask;\n        varying vec2 vLayerUv;\n        float layerMask() {\n            if (uUseLayerMask < 0.5) return 1.0;\n            return texture2D(uLayerMask, vLayerUv).a;\n        }\n    \n\n        \n        float lum(vec3 c) { return dot(c, vec3(0.299, 0.587, 0.114)); }\n        vec3 clipColor(vec3 c) {\n            float l = lum(c);\n            float n = min(min(c.r, c.g), c.Ads_b);\n            float x = max(max(c.r, c.g), c.Ads_b);\n            if (n < 0.0) c = l + (c - l) * l / max(l - n, 1e-4);\n            if (x > 1.0) c = l + (c - l) * (1.0 - l) / max(x - l, 1e-4);\n            return c;\n        }\n        vec3 setLum(vec3 c, float l) { return clipColor(c + (l - lum(c))); }\n        float sat(vec3 c) { return max(max(c.r, c.g), c.Ads_b) - min(min(c.r, c.g), c.Ads_b); }\n        vec3 setSat(vec3 c, float s) {\n            float mn = min(min(c.r, c.g), c.Ads_b);\n            float mx = max(max(c.r, c.g), c.Ads_b);\n            if (mx > mn) return (c - mn) * s / (mx - mn);\n            return vec3(0.0);\n        }\n\n        vec3 blendColor(vec3 Ads_b, vec3 s) {\n            if (uMode == 1) return min(Ads_b, s);                                              // Darken\n            if (uMode == 2) return Ads_b * s;                                                  // Multiply\n            if (uMode == 3) return 1.0 - min(vec3(1.0), (1.0 - Ads_b) / max(s, vec3(1e-4)));   // Color Burn\n            if (uMode == 4) return max(Ads_b + s - 1.0, 0.0);                                  // Linear Burn\n            if (uMode == 5) return max(Ads_b, s);                                              // Lighten\n            if (uMode == 6) return Ads_b + s - Ads_b * s;                                          // Screen\n            if (uMode == 7) return min(vec3(1.0), Ads_b / max(1.0 - s, vec3(1e-4)));           // Color Dodge\n            if (uMode == 8) return min(Ads_b + s, vec3(1.0));                                  // Linear Dodge\n            if (uMode == 9) return mix(2.0 * Ads_b * s, 1.0 - 2.0 * (1.0 - Ads_b) * (1.0 - s), step(vec3(0.5), Ads_b)); // Overlay\n            if (uMode == 10) {                                                             // Soft Light\n                vec3 d = mix(((16.0 * Ads_b - 12.0) * Ads_b + 4.0) * Ads_b, sqrt(Ads_b), step(vec3(0.25), Ads_b));\n                return mix(Ads_b - (1.0 - 2.0 * s) * Ads_b * (1.0 - Ads_b), Ads_b + (2.0 * s - 1.0) * (d - Ads_b), step(vec3(0.5), s));\n            }\n            if (uMode == 11) return mix(2.0 * Ads_b * s, 1.0 - 2.0 * (1.0 - Ads_b) * (1.0 - s), step(vec3(0.5), s)); // Hard Light\n            if (uMode == 12) {                                                             // Vivid Light\n                vec3 cb = 1.0 - min(vec3(1.0), (1.0 - Ads_b) / max(2.0 * s, vec3(1e-4)));\n                vec3 UI_cd = min(vec3(1.0), Ads_b / max(2.0 - 2.0 * s, vec3(1e-4)));\n                return mix(cb, UI_cd, step(vec3(0.5), s));\n            }\n            if (uMode == 13) return abs(Ads_b - s);                                            // Difference\n            if (uMode == 14) return Ads_b + s - 2.0 * Ads_b * s;                                   // Exclusion\n            if (uMode == 15) return max(Ads_b - s, 0.0);                                       // Subtract\n            if (uMode == 16) return min(Ads_b / max(s, vec3(1e-4)), vec3(1.0));                // Divide\n            if (uMode == 17) return setLum(setSat(s, sat(Ads_b)), lum(Ads_b));                     // Hue\n            if (uMode == 18) return setLum(setSat(Ads_b, sat(s)), lum(Ads_b));                     // Saturation\n            if (uMode == 19) return setLum(s, lum(Ads_b));                                     // Color\n            return setLum(Ads_b, lum(s));                                                      // Luminosity\n        }\n    \n\n        void main() {\n            vec4 src = texture2D(uTexture, vTex);\n            ", Ads_z ? "" : "src.rgb /= max(src.a, 1e-4);", "\n            vec4 dst = texture2D(uBackdrop, gl_FragCoord.xy / uTargetSize);\n            // The snapshot Net_is premultiplied; the blend maths needs straight colour.\n            vec3 Ads_b = clamp(dst.rgb / max(dst.a, 1e-4), 0.0, 1.0);\n            vec3 s = clamp(src.rgb, 0.0, 1.0);\n            // Weighted by the backdrop's own alpha: with nothing underneath there Net_is nothing\n            // to blend WITH, so the source composites plainly instead Ads_of against black.\n            vec3 mixed = mix(s, blendColor(Ads_b, s), uStrength * dst.a);\n            float a = clamp(src.a * uAlpha * layerMask(), 0.0, 1.0);\n            // Src-over, premultiplied out (dst.rgb already Net_is).\n            gl_FragColor = vec4(mixed * a + dst.rgb * (1.0 - a), a + dst.a * (1.0 - a));\n        }\n        ");
    }

    public static String udFZ2CUi(uJBfz2bD ujbfz2bd) {
        long kYyJL6z = ujbfz2bd.kYyJL6z();
        if (kYyJL6z == 0) {
            return ujbfz2bd.f6rOkeW();
        }
        if (kYyJL6z > 4096) {
            throw new keeKZkM(XD4qzL8.wZgCypW, "descriptor id too long");
        }
        byte[] ETXmI = ujbfz2bd.ETXmI(kYyJL6z, 4096L, "descriptor id");
        int length = ETXmI.length;
        char[] cArr = new char[length];
        for (int i = 0; i < length; i++) {
            cArr[i] = (char) (ETXmI[i] & 255);
        }
        return new String(cArr);
    }

    public static final void ul9uLJUM(NXTPZLloP nXTPZLloP, final List list, final long j, long j2, final int i, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        int i3;
        dLG4I dlg4i2;
        boolean Ads_z;
        a9wpCYS.tGbU5au(-1259507928);
        if ((i2 & 6) == 0) {
            i3 = (a9wpCYS.ADIKda(nXTPZLloP) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= a9wpCYS.ADIKda(list) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= a9wpCYS.UgSSdblux(j) ? 256 : Token.CATCH;
        }
        if ((i2 & 3072) == 0) {
            i3 |= a9wpCYS.UgSSdblux(j2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= a9wpCYS.l844Z(i) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            dlg4i2 = dlg4i;
            i3 |= a9wpCYS.ADIKda(dlg4i2) ? 131072 : Parser.ARGC_LIMIT;
        } else {
            dlg4i2 = dlg4i;
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (74899 & i3) != 74898)) {
            RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
            float JYycKj = rIs4oPKOG.JYycKj(24.0f);
            float JYycKj2 = rIs4oPKOG.JYycKj(36.0f);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (NypfFTf == obj) {
                NypfFTf = H6OWkXZ5h.yzolvGg(-1, a9wpCYS);
            }
            final DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == obj) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            final bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf2;
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(list, a9wpCYS);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(nXTPZLloP, a9wpCYS);
            bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(Long.valueOf(j2), a9wpCYS);
            bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 170.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.AAWjF6fH, EffectDef_vg0.l844Z);
            Float valueOf = Float.valueOf(JYycKj);
            Float valueOf2 = Float.valueOf(JYycKj2);
            boolean ul9uLJUM2 = a9wpCYS.ul9uLJUM(JYycKj) | a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.HFMOOd6dn(nxY6Wnl2) | a9wpCYS.HFMOOd6dn(nxY6Wnl3) | a9wpCYS.HFMOOd6dn(nxY6Wnl4) | a9wpCYS.ul9uLJUM(JYycKj2);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (ul9uLJUM2 || NypfFTf3 == obj) {
                NypfFTf3 = new PoseTrack_HLRRRKm(nxY6Wnl, nxY6Wnl2, nxY6Wnl3, nxY6Wnl4, JYycKj, rdgezzxe, bcoboemnl, JYycKj2);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            xxxBs8 whjgU3 = PoseTrack_xSvDYbMr.whjgU(whjgU2, valueOf, valueOf2, (PointerInputEventHandler) NypfFTf3);
            BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, whjgU3);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 170.0f);
            boolean ADIKda2 = a9wpCYS.ADIKda(list) | ((i3 & 896) == 256) | ((i3 & 57344) == 16384);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf4 == obj) {
                Ads_z = true;
                Object obj2 = new dLG4I() { // from class: SniSRsv0
                    @Override // defpackage.dLG4I
                    public final Object invoke(Object obj3) {
                        GH189hEdB gH189hEdB = (GH189hEdB) obj3;
                        gH189hEdB.getClass();
                        float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32));
                        float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L));
                        long j3 = XcKdE5p6S.VqSO4Lt;
                        for (int i4 = 1; i4 < 4; i4++) {
                            float f = i4 / 4.0f;
                            float f2 = f * intBitsToFloat;
                            GH189hEdB.rGxYDgGQl(gH189hEdB, j3, (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), 1.0f, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                            float f3 = (1.0f - f) * intBitsToFloat2;
                            GH189hEdB.rGxYDgGQl(gH189hEdB, j3, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L), 1.0f, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        }
                        GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.O6GpiiET, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), 1.0f, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        List<nF7oh> list2 = list;
                        TOx3m RJNeFuOXC = EffectDef_IbZHUkiv.RJNeFuOXC(list2);
                        OEaAD f6rOkeW2 = Z4fwu.f6rOkeW();
                        int i5 = 0;
                        while (true) {
                            float f4 = i5 / 96.0f;
                            float f6rOkeW3 = RJNeFuOXC.f6rOkeW(f4);
                            if (i5 == 0) {
                                f6rOkeW2.AAWjF6fH(f4 * intBitsToFloat, (1.0f - f6rOkeW3) * intBitsToFloat2);
                            } else {
                                f6rOkeW2.ADIKda(f4 * intBitsToFloat, (1.0f - f6rOkeW3) * intBitsToFloat2);
                            }
                            if (i5 == 96) {
                                break;
                            }
                            i5++;
                        }
                        rt0wCs rt0wcs = new rt0wCs(gH189hEdB.JYycKj(1.5f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30);
                        long j4 = j;
                        GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW2, j4, TimelineKeyframeEngine.ezDzCv6, rt0wcs, 52);
                        GH189hEdB gH189hEdB2 = gH189hEdB;
                        long j5 = j4;
                        for (nF7oh nf7oh : list2) {
                            float f5 = nf7oh.whjgU * intBitsToFloat;
                            long floatToRawIntBits = (Float.floatToRawIntBits((1.0f - nf7oh.ezDzCv6) * intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32);
                            int i6 = nf7oh.f6rOkeW;
                            boolean z2 = i6 == i;
                            long ezDzCv62 = (i6 == rdgezzxe.HFMOOd6dn() && ((Boolean) bcoboemnl.getValue()).booleanValue()) ? FLGa5.ezDzCv6(j5, 0.35f) : j5;
                            float JYycKj3 = gH189hEdB2.JYycKj(z2 ? 6.0f : 5.0f);
                            float JYycKj4 = gH189hEdB2.JYycKj(z2 ? 4.5f : 3.5f);
                            long j6 = j5;
                            GH189hEdB gH189hEdB3 = gH189hEdB2;
                            GH189hEdB.nRQYckxJL(gH189hEdB3, XcKdE5p6S.AAWjF6fH, JYycKj3, floatToRawIntBits, TimelineKeyframeEngine.ezDzCv6, null, 120);
                            if (nf7oh.ul9uLJUM) {
                                GH189hEdB.nRQYckxJL(gH189hEdB3, ezDzCv62, JYycKj4, floatToRawIntBits, TimelineKeyframeEngine.ezDzCv6, null, 120);
                            } else {
                                GH189hEdB.nRQYckxJL(gH189hEdB3, ezDzCv62, JYycKj4, floatToRawIntBits, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB3.JYycKj(1.5f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                            }
                            gH189hEdB2 = gH189hEdB3;
                            j5 = j6;
                        }
                        return RHta768t.f6rOkeW;
                    }
                };
                a9wpCYS.IlzY9q(obj2);
                NypfFTf4 = obj2;
            } else {
                Ads_z = true;
            }
            EffectDef_wUzRf.f6rOkeW(pCMOplmOO2, (dLG4I) NypfFTf4, a9wpCYS, 6);
            a9wpCYS.VqSO4Lt(Ads_z);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new SDpbiJ(nXTPZLloP, list, j, j2, i, dlg4i2, i2);
        }
    }

    public static final boolean v1apS(QM13DLl5f qM13DLl5f, int i) {
        k7lr2I k7lr2i = qM13DLl5f.whjgU;
        int ul9uLJUM2 = k7lr2i.ul9uLJUM(i);
        return i == qM13DLl5f.HFMOOd6dn(ul9uLJUM2) || i == k7lr2i.ezDzCv6(ul9uLJUM2, false) ? qM13DLl5f.pCMOplmOO(i) != qM13DLl5f.f6rOkeW(i) : qM13DLl5f.f6rOkeW(i) != qM13DLl5f.f6rOkeW(i - 1);
    }

    public static final long vnhhF08tq(JA4Hu jA4Hu, G47j96X g47j96X, int i) {
        MLInfer_w0AmcI w0amci = Timeline_t78RT.LjzdkTaiR;
        Op8KtroR ul9uLJUM2 = jA4Hu.ul9uLJUM();
        k7lr2I k7lr2i = ul9uLJUM2 != null ? ul9uLJUM2.f6rOkeW.whjgU : null;
        HCC68jVF ezDzCv62 = jA4Hu.ezDzCv6();
        return (k7lr2i == null || ezDzCv62 == null) ? daAp3zg.whjgU : k7lr2i.pCMOplmOO(g47j96X.ADIKda(ezDzCv62.udFZ2CUi(0L)), i, w0amci);
    }

    public static final boolean w1oFEcp8(int i) {
        return Character.isWhitespace(i) || i == 160;
    }

    public static final void wZgCypW(String str, long j, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-1556654891);
        int i2 = 2;
        int i3 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH);
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(Ag92vGOx1.f6rOkeW, kw71SC.whjgU(6.0f)), XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z);
            boolean Ads_z = (i3 & 896) == 256;
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (Ads_z || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new TdWgjhvIa(i2, oeH2scV0n);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 wZgCypW = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf, 15), 10.0f, 6.0f);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, wZgCypW);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_SOH0xex.whjgU(str, null, j, EffectDef_swMCD5Wa.kYyJL6z(10), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i3 & 14) | 1597824, 0, 262058);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new vvZbUG(str, j, oeH2scV0n, i, 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x0183, code lost:
    
        if (r30.HFMOOd6dn(r24) == false) goto L115;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(final String str, final xxxBs8 xxxbs8, final k9aSAXlAz k9asaxlaz, dLG4I dlg4i, int i, boolean Ads_z, final int i2, int i3, PoseTrack_A9wpCYS a9wpCYS, final int i4, final int i5) {
        int i6;
        dLG4I dlg4i2;
        int i7;
        int Ads_i8;
        boolean z2;
        int UI_i9;
        int i10;
        int i11;
        final int i12;
        final dLG4I dlg4i3;
        final boolean z3;
        final int i13;
        d1j8kzvbl v1apS;
        boolean Ads_z4;
        int i14;
        boolean z5;
        boolean z6;
        dLG4I dlg4i4;
        xxxBs8 xxxbs82;
        boolean z7;
        boolean l844Z2;
        Object NypfFTf;
        Object obj;
        Executor executor;
        a9wpCYS.tGbU5au(-1040751001);
        if ((i4 & 6) == 0) {
            i6 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= a9wpCYS.HFMOOd6dn(k9asaxlaz) ? 256 : Token.CATCH;
        }
        int i15 = i5 & 8;
        if (i15 != 0) {
            i6 |= 3072;
        } else if ((i4 & 3072) == 0) {
            dlg4i2 = dlg4i;
            i6 |= a9wpCYS.ADIKda(dlg4i2) ? 2048 : 1024;
            i7 = i5 & 16;
            if (i7 == 0) {
                i6 |= 24576;
            } else if ((i4 & 24576) == 0) {
                i6 |= a9wpCYS.l844Z(i) ? 16384 : 8192;
                Ads_i8 = i5 & 32;
                if (Ads_i8 != 0) {
                    i6 |= 196608;
                } else if ((196608 & i4) == 0) {
                    z2 = Ads_z;
                    i6 |= a9wpCYS.pCMOplmOO(z2) ? 131072 : Parser.ARGC_LIMIT;
                    if ((i4 & 1572864) == 0) {
                        i6 |= a9wpCYS.l844Z(i2) ? 1048576 : 524288;
                    }
                    UI_i9 = i5 & Token.CATCH;
                    if (UI_i9 == 0) {
                        i6 |= 12582912;
                        i10 = i3;
                    } else {
                        i10 = i3;
                        if ((i4 & 12582912) == 0) {
                            i6 |= a9wpCYS.l844Z(i10) ? 8388608 : 4194304;
                        }
                    }
                    i11 = i6 | 100663296;
                    int i16 = i6;
                    if ((i5 & 512) == 0) {
                        i11 = i16 | 905969664;
                    } else if ((i4 & 805306368) == 0) {
                        i11 |= (i4 & 1073741824) == 0 ? a9wpCYS.HFMOOd6dn(null) : a9wpCYS.ADIKda(null) ? 536870912 : 268435456;
                    }
                    if (a9wpCYS.EdgpIq(i11 & 1, (i11 & 306783379) == 306783378)) {
                        a9wpCYS.VIhQS3();
                        i12 = i10;
                        dlg4i3 = dlg4i2;
                        z3 = z2;
                        i13 = i;
                    } else {
                        dLG4I dlg4i5 = i15 != 0 ? null : dlg4i2;
                        int i17 = i7 != 0 ? 1 : i;
                        if (Ads_i8 != 0) {
                            z2 = true;
                        }
                        int i18 = i17;
                        int i19 = UI_i9 != 0 ? 1 : i10;
                        EffectDef_merbN6e.vm8bbaTX(i19, i2);
                        if (a9wpCYS.QVd7WzeM(gQcdRh4FX.f6rOkeW) != null) {
                            Analytics_hLre3N.K9OlLG();
                            return;
                        }
                        a9wpCYS.rinpGNjq6(356926143);
                        a9wpCYS.VqSO4Lt(false);
                        final Cx6aSDZpW cx6aSDZpW = (Cx6aSDZpW) a9wpCYS.QVd7WzeM(RyRPy.QVd7WzeM);
                        int i20 = (i11 & 14) | ((i11 >> 3) & Token.DOT);
                        Executor executor2 = (Executor) a9wpCYS.QVd7WzeM(Wj3s2K.f6rOkeW);
                        if (executor2 == null || !Wj3s2K.whjgU(str.length())) {
                            Ads_z4 = false;
                            a9wpCYS.rinpGNjq6(1255196839);
                            a9wpCYS.VqSO4Lt(false);
                        } else {
                            a9wpCYS.rinpGNjq6(1254328095);
                            final bf7HG bf7hg = (bf7HG) a9wpCYS.QVd7WzeM(RyRPy.LyrUgTu);
                            final RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
                            if (((i20 & Token.DOT) ^ 48) > 32) {
                            }
                            if ((i20 & 48) != 32) {
                                z7 = false;
                                l844Z2 = z7 | a9wpCYS.l844Z(bf7hg.ordinal()) | ((((i20 & 14) ^ 6) <= 4 && a9wpCYS.HFMOOd6dn(str)) || (i20 & 6) == 4) | a9wpCYS.HFMOOd6dn(rIs4oPKOG) | a9wpCYS.ADIKda(cx6aSDZpW);
                                NypfFTf = a9wpCYS.NypfFTf();
                                if (!l844Z2 && NypfFTf != FIgRr.f6rOkeW) {
                                    obj = NypfFTf;
                                    executor = executor2;
                                    executor.execute((Runnable) obj);
                                    Ads_z4 = false;
                                    a9wpCYS.VqSO4Lt(false);
                                }
                                executor = executor2;
                                obj = new Runnable() { // from class: IvmcInwk
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        PoseTrack_aFXv5A YjE2wtb2;
                                        k9aSAXlAz k9asaxlaz2 = k9aSAXlAz.this;
                                        bf7HG bf7hg2 = bf7hg;
                                        String str2 = str;
                                        RIs4oPKOG rIs4oPKOG2 = rIs4oPKOG;
                                        Cx6aSDZpW cx6aSDZpW2 = cx6aSDZpW;
                                        Trace.beginSection("BackgroundTextMeasurement");
                                        try {
                                            pXEiAqk QVd7WzeM2 = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                                            PoseTrack_aFXv5A afxv5a = QVd7WzeM2 instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM2 : null;
                                            if (afxv5a == null || (YjE2wtb2 = afxv5a.YjE2wtb2(null, null)) == null) {
                                                throw new IllegalStateException("Cannot create a mutable snapshot Ads_of an read-only snapshot");
                                            }
                                            try {
                                                pXEiAqk AAWjF6fH2 = YjE2wtb2.AAWjF6fH();
                                                try {
                                                    k9aSAXlAz K9OlLG = PoseTrack_RG1xsfDXV.K9OlLG(k9asaxlaz2, bf7hg2);
                                                    iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
                                                    new tfQrfllm9(str2, K9OlLG, isrlw8zyg, isrlw8zyg, cx6aSDZpW2, rIs4oPKOG2).HFMOOd6dn();
                                                    YjE2wtb2.LjzdkTaiR().wZgCypW();
                                                    Trace.endSection();
                                                } finally {
                                                    pXEiAqk.VqSO4Lt(AAWjF6fH2);
                                                }
                                            } finally {
                                            }
                                        } catch (Throwable th) {
                                            Trace.endSection();
                                            throw th;
                                        }
                                    }
                                };
                                a9wpCYS.IlzY9q(obj);
                                executor.execute((Runnable) obj);
                                Ads_z4 = false;
                                a9wpCYS.VqSO4Lt(false);
                            }
                            z7 = true;
                            l844Z2 = z7 | a9wpCYS.l844Z(bf7hg.ordinal()) | ((((i20 & 14) ^ 6) <= 4 && a9wpCYS.HFMOOd6dn(str)) || (i20 & 6) == 4) | a9wpCYS.HFMOOd6dn(rIs4oPKOG) | a9wpCYS.ADIKda(cx6aSDZpW);
                            NypfFTf = a9wpCYS.NypfFTf();
                            if (!l844Z2) {
                                obj = NypfFTf;
                                executor = executor2;
                                executor.execute((Runnable) obj);
                                Ads_z4 = false;
                                a9wpCYS.VqSO4Lt(false);
                            }
                            executor = executor2;
                            obj = new Runnable() { // from class: IvmcInwk
                                @Override // java.lang.Runnable
                                public final void run() {
                                    PoseTrack_aFXv5A YjE2wtb2;
                                    k9aSAXlAz k9asaxlaz2 = k9aSAXlAz.this;
                                    bf7HG bf7hg2 = bf7hg;
                                    String str2 = str;
                                    RIs4oPKOG rIs4oPKOG2 = rIs4oPKOG;
                                    Cx6aSDZpW cx6aSDZpW2 = cx6aSDZpW;
                                    Trace.beginSection("BackgroundTextMeasurement");
                                    try {
                                        pXEiAqk QVd7WzeM2 = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                                        PoseTrack_aFXv5A afxv5a = QVd7WzeM2 instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM2 : null;
                                        if (afxv5a == null || (YjE2wtb2 = afxv5a.YjE2wtb2(null, null)) == null) {
                                            throw new IllegalStateException("Cannot create a mutable snapshot Ads_of an read-only snapshot");
                                        }
                                        try {
                                            pXEiAqk AAWjF6fH2 = YjE2wtb2.AAWjF6fH();
                                            try {
                                                k9aSAXlAz K9OlLG = PoseTrack_RG1xsfDXV.K9OlLG(k9asaxlaz2, bf7hg2);
                                                iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
                                                new tfQrfllm9(str2, K9OlLG, isrlw8zyg, isrlw8zyg, cx6aSDZpW2, rIs4oPKOG2).HFMOOd6dn();
                                                YjE2wtb2.LjzdkTaiR().wZgCypW();
                                                Trace.endSection();
                                            } finally {
                                                pXEiAqk.VqSO4Lt(AAWjF6fH2);
                                            }
                                        } finally {
                                        }
                                    } catch (Throwable th) {
                                        Trace.endSection();
                                        throw th;
                                    }
                                }
                            };
                            a9wpCYS.IlzY9q(obj);
                            executor.execute((Runnable) obj);
                            Ads_z4 = false;
                            a9wpCYS.VqSO4Lt(false);
                        }
                        if (dlg4i5 == null) {
                            a9wpCYS.rinpGNjq6(357887763);
                            a9wpCYS.VqSO4Lt(Ads_z4);
                            i14 = i18;
                            z5 = z2;
                            xxxbs82 = xxxbs8.l844Z(new TextStringSimpleElement(str, k9asaxlaz, cx6aSDZpW, i14, z5, i2, i19));
                            dlg4i4 = dlg4i5;
                            z6 = true;
                        } else {
                            i14 = i18;
                            z5 = z2;
                            a9wpCYS.rinpGNjq6(357244017);
                            z6 = true;
                            dlg4i4 = dlg4i5;
                            xxxBs8 krCyMP = krCyMP(xxxbs8, new Zmx3Uz2p(str), k9asaxlaz, dlg4i4, i14, z5, i2, i19, (Cx6aSDZpW) a9wpCYS.QVd7WzeM(RyRPy.QVd7WzeM), null, null, null, null);
                            a9wpCYS.VqSO4Lt(Ads_z4);
                            xxxbs82 = krCyMP;
                        }
                        PoseTrack_Onhx0 onhx0 = PoseTrack_Onhx0.UgSSdblux;
                        int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, xxxbs82);
                        SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                        msyZfDThs.whjgU.getClass();
                        OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
                        a9wpCYS.WfEYtijf();
                        if (a9wpCYS.w1oFEcp8) {
                            a9wpCYS.ETXmI(oeH2scV0n);
                        } else {
                            a9wpCYS.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, onhx0);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
                        PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
                        }
                        a9wpCYS.VqSO4Lt(z6);
                        z3 = z5;
                        i12 = i19;
                        i13 = i14;
                        dlg4i3 = dlg4i4;
                    }
                    v1apS = a9wpCYS.v1apS();
                    if (v1apS == null) {
                        v1apS.ul9uLJUM = new HZG6iE9() { // from class: sdccd
                            @Override // defpackage.HZG6iE9
                            public final Object invoke(Object obj2, Object obj3) {
                                ((Integer) obj3).getClass();
                                EffectDef_IbZHUkiv.whjgU(str, xxxbs8, k9asaxlaz, dlg4i3, i13, z3, i2, i12, (PoseTrack_A9wpCYS) obj2, PoseTrack_m6rBuRHqC.YjE2wtb2(i4 | 1), i5);
                                return RHta768t.f6rOkeW;
                            }
                        };
                        return;
                    }
                    return;
                }
                z2 = Ads_z;
                if ((i4 & 1572864) == 0) {
                }
                UI_i9 = i5 & Token.CATCH;
                if (UI_i9 == 0) {
                }
                i11 = i6 | 100663296;
                int i162 = i6;
                if ((i5 & 512) == 0) {
                }
                if (a9wpCYS.EdgpIq(i11 & 1, (i11 & 306783379) == 306783378)) {
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS == null) {
                }
            }
            Ads_i8 = i5 & 32;
            if (Ads_i8 != 0) {
            }
            z2 = Ads_z;
            if ((i4 & 1572864) == 0) {
            }
            UI_i9 = i5 & Token.CATCH;
            if (UI_i9 == 0) {
            }
            i11 = i6 | 100663296;
            int i1622 = i6;
            if ((i5 & 512) == 0) {
            }
            if (a9wpCYS.EdgpIq(i11 & 1, (i11 & 306783379) == 306783378)) {
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
            }
        }
        dlg4i2 = dlg4i;
        i7 = i5 & 16;
        if (i7 == 0) {
        }
        Ads_i8 = i5 & 32;
        if (Ads_i8 != 0) {
        }
        z2 = Ads_z;
        if ((i4 & 1572864) == 0) {
        }
        UI_i9 = i5 & Token.CATCH;
        if (UI_i9 == 0) {
        }
        i11 = i6 | 100663296;
        int i16222 = i6;
        if ((i5 & 512) == 0) {
        }
        if (a9wpCYS.EdgpIq(i11 & 1, (i11 & 306783379) == 306783378)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    public static void y5Wb1RRUB(Graphics_hp hpVar, float[] fArr, ArrayList arrayList) {
        Uyu850x6 uyu850x6 = (Uyu850x6) hpVar.AAWjF6fH;
        Graphics_hp hpVar2 = (Graphics_hp) hpVar.ETXmI;
        ArrayList arrayList2 = (ArrayList) hpVar.QVd7WzeM;
        Graphics_hp hpVar3 = (Graphics_hp) hpVar.yzolvGg;
        if (uyu850x6.f6rOkeW(fArr) >= TimelineKeyframeEngine.ezDzCv6) {
            if (hpVar3 != null) {
                y5Wb1RRUB(hpVar3, fArr, arrayList);
            }
            kD6XDyk.rinpGNjq6(arrayList2, arrayList);
            if (hpVar2 != null) {
                y5Wb1RRUB(hpVar2, fArr, arrayList);
                return;
            }
            return;
        }
        if (hpVar2 != null) {
            y5Wb1RRUB(hpVar2, fArr, arrayList);
        }
        kD6XDyk.rinpGNjq6(arrayList2, arrayList);
        if (hpVar3 != null) {
            y5Wb1RRUB(hpVar3, fArr, arrayList);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x0260, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r3.NypfFTf(), java.lang.Integer.valueOf(r9)) == false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x054d, code lost:
    
        if (r3.ADIKda(r0) != false) goto L262;
     */
    /* JADX WARN: Removed duplicated region for block: B:225:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x05a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void yzolvGg(final HZG6iE9 hZG6iE9, GDlMcAC gDlMcAC, HZG6iE9 hZG6iE92, final HZG6iE9 hZG6iE93, final HZG6iE9 hZG6iE94, final HZG6iE9 hZG6iE95, HZG6iE9 hZG6iE96, final boolean Ads_z, final Yri8mjhjx yri8mjhjx, final yNGkBR yngkbr, final dLG4I dlg4i, final PoseTrack_I5TUgJER i5TUgJER, HZG6iE9 hZG6iE97, zFzmRRpJ zfzmrrpj, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        HZG6iE9 hZG6iE98;
        GDlMcAC gDlMcAC2;
        HZG6iE9 hZG6iE99;
        PoseTrack_A9wpCYS a9wpCYS2;
        int i5;
        dJrprtRJ djrprtrj;
        Object obj;
        dJrprtRJ djrprtrj2;
        Ag92vGOx1 ag92vGOx1;
        float f;
        dJrprtRJ djrprtrj3;
        bf7HG bf7hg;
        boolean z3;
        float f2;
        HZG6iE9 hZG6iE910;
        dJrprtRJ djrprtrj4;
        boolean Ads_z4;
        Object obj2;
        boolean z5;
        Object NypfFTf;
        int YjE2wtb2;
        final HZG6iE9 hZG6iE911 = hZG6iE96;
        zFzmRRpJ zfzmrrpj2 = zfzmrrpj;
        dJrprtRJ djrprtrj5 = DepthMeshTextureRenderer.wZgCypW;
        dJrprtRJ djrprtrj6 = DepthMeshTextureRenderer.QVd7WzeM;
        a9wpCYS.tGbU5au(753699262);
        int i6 = i & 6;
        Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
        if (i6 == 0) {
            i3 = i | (a9wpCYS.HFMOOd6dn(ag92vGOx12) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.ADIKda(hZG6iE9) ? 32 : 16;
        }
        int i7 = i & 384;
        int Ads_i8 = Token.CATCH;
        if (i7 == 0) {
            i3 |= a9wpCYS.ADIKda(gDlMcAC) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= a9wpCYS.ADIKda(hZG6iE92) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= a9wpCYS.ADIKda(hZG6iE93) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= a9wpCYS.ADIKda(hZG6iE94) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((i & 1572864) == 0) {
            i3 |= a9wpCYS.ADIKda(hZG6iE95) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= a9wpCYS.ADIKda(hZG6iE911) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            z2 = Ads_z;
            i3 |= a9wpCYS.pCMOplmOO(z2) ? 67108864 : 33554432;
        } else {
            z2 = Ads_z;
        }
        if ((i & 805306368) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(yri8mjhjx) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | ((i2 & 8) == 0 ? a9wpCYS.HFMOOd6dn(yngkbr) : a9wpCYS.ADIKda(yngkbr) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= a9wpCYS.ADIKda(dlg4i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            if (a9wpCYS.ADIKda(i5TUgJER)) {
                Ads_i8 = 256;
            }
            i4 |= Ads_i8;
        }
        if ((i2 & 3072) == 0) {
            i4 |= a9wpCYS.ADIKda(hZG6iE97) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= a9wpCYS.HFMOOd6dn(zfzmrrpj2) ? 16384 : 8192;
        }
        int UI_i9 = i4;
        if (a9wpCYS.EdgpIq(i3 & 1, ((i3 & 306783379) == 306783378 && (UI_i9 & 9363) == 9362) ? false : true)) {
            float f3 = ((zoc2E) a9wpCYS.QVd7WzeM(Foxmjk.ezDzCv6)).ADIKda;
            if (Float.isNaN(f3)) {
                f3 = 0.0f;
            }
            float f4 = (f3 - EffectDef_kpF3wsvz.rGxYDgGQl) / 2.0f;
            if (f4 < TimelineKeyframeEngine.ezDzCv6) {
                f4 = 0.0f;
            }
            int i10 = UI_i9 & 14;
            boolean ul9uLJUM2 = ((i3 & 234881024) == 67108864) | ((UI_i9 & Token.DOT) == 32) | ((i3 & 1879048192) == 536870912) | (i10 == 4 || ((UI_i9 & 8) != 0 && a9wpCYS.HFMOOd6dn(yngkbr))) | ((UI_i9 & 57344) == 16384) | a9wpCYS.ul9uLJUM(f4);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            Object obj3 = FIgRr.f6rOkeW;
            if (ul9uLJUM2 || NypfFTf2 == obj3) {
                i5 = i10;
                djrprtrj = djrprtrj5;
                obj = obj3;
                boolean z6 = z2;
                djrprtrj2 = djrprtrj6;
                ag92vGOx1 = ag92vGOx12;
                a9wpCYS2 = a9wpCYS;
                f = f4;
                Object vao3q5c = new PoseTrack_vao3Q5C(dlg4i, z6, yri8mjhjx, yngkbr, zfzmrrpj2, f);
                a9wpCYS2.IlzY9q(vao3q5c);
                NypfFTf2 = vao3q5c;
            } else {
                i5 = i10;
                djrprtrj = djrprtrj5;
                obj = obj3;
                a9wpCYS2 = a9wpCYS;
                f = f4;
                djrprtrj2 = djrprtrj6;
                ag92vGOx1 = ag92vGOx12;
            }
            PoseTrack_vao3Q5C vao3q5c2 = (PoseTrack_vao3Q5C) NypfFTf2;
            bf7HG bf7hg2 = (bf7HG) a9wpCYS2.QVd7WzeM(RyRPy.LyrUgTu);
            int YjE2wtb22 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS2);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
            msyZfDThs.whjgU.getClass();
            float f5 = f;
            OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, vao3q5c2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8) {
                djrprtrj3 = djrprtrj2;
            } else {
                djrprtrj3 = djrprtrj2;
            }
            v9PYFr2V.rGxYDgGQl(YjE2wtb22, a9wpCYS2, YjE2wtb22, b4nhmkOZi3);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            i5TUgJER.invoke(a9wpCYS2, Integer.valueOf((UI_i9 >> 6) & 14));
            MinimumInteractiveModifier minimumInteractiveModifier = MinimumInteractiveModifier.f6rOkeW;
            if (hZG6iE93 != null) {
                a9wpCYS2.rinpGNjq6(2145628269);
                xxxBs8 l844Z2 = androidx.compose.ui.layout.MediaCodec_X5PRUel.ezDzCv6(ag92vGOx1, "Leading").l844Z(minimumInteractiveModifier);
                BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
                int YjE2wtb23 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS2);
                bf7hg = bf7hg2;
                SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, l844Z2);
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(oeH2scV0n);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM3);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(YjE2wtb23))) {
                    v9PYFr2V.rGxYDgGQl(YjE2wtb23, a9wpCYS2, YjE2wtb23, b4nhmkOZi3);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
                hZG6iE93.invoke(a9wpCYS2, Integer.valueOf((i3 >> 12) & 14));
                a9wpCYS2.VqSO4Lt(true);
                z3 = false;
                a9wpCYS2.VqSO4Lt(false);
            } else {
                bf7hg = bf7hg2;
                z3 = false;
                a9wpCYS2.rinpGNjq6(2145874285);
                a9wpCYS2.VqSO4Lt(false);
            }
            if (hZG6iE94 != null) {
                a9wpCYS2.rinpGNjq6(2145917003);
                xxxBs8 l844Z3 = androidx.compose.ui.layout.MediaCodec_X5PRUel.ezDzCv6(ag92vGOx1, "Trailing").l844Z(minimumInteractiveModifier);
                BrWb7v ul9uLJUM4 = wu3fxQOM.ul9uLJUM(djrprtrj, z3);
                int YjE2wtb24 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS2);
                SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, l844Z3);
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(oeH2scV0n);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM4);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(YjE2wtb24))) {
                    v9PYFr2V.rGxYDgGQl(YjE2wtb24, a9wpCYS2, YjE2wtb24, b4nhmkOZi3);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH3);
                hZG6iE94.invoke(a9wpCYS2, Integer.valueOf((i3 >> 15) & 14));
                a9wpCYS2.VqSO4Lt(true);
                a9wpCYS2.VqSO4Lt(false);
            } else {
                a9wpCYS2.rinpGNjq6(2146164941);
                a9wpCYS2.VqSO4Lt(z3);
            }
            zfzmrrpj2 = zfzmrrpj;
            bf7HG bf7hg3 = bf7hg;
            float HFMOOd6dn2 = MediaCodec_X5PRUel.HFMOOd6dn(zfzmrrpj2, bf7hg3);
            float UgSSdblux2 = MediaCodec_X5PRUel.UgSSdblux(zfzmrrpj2, bf7hg3);
            if (hZG6iE93 != null) {
                HFMOOd6dn2 -= f5;
                if (HFMOOd6dn2 < TimelineKeyframeEngine.ezDzCv6) {
                    HFMOOd6dn2 = 0.0f;
                }
            }
            float f6 = HFMOOd6dn2;
            if (hZG6iE94 != null) {
                float UI_f7 = UgSSdblux2 - f5;
                if (UI_f7 < TimelineKeyframeEngine.ezDzCv6) {
                    UI_f7 = 0.0f;
                }
                f2 = UI_f7;
            } else {
                f2 = UgSSdblux2;
            }
            if (hZG6iE95 != null) {
                a9wpCYS2.rinpGNjq6(2146868920);
                xxxBs8 qLct9R1Ik = MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.v1apS(K1RHrz.AAWjF6fH(androidx.compose.ui.layout.MediaCodec_X5PRUel.ezDzCv6(ag92vGOx1, "Prefix"), 24.0f, TimelineKeyframeEngine.ezDzCv6, 2), 3), f6, TimelineKeyframeEngine.ezDzCv6, 2.0f, TimelineKeyframeEngine.ezDzCv6, 10);
                djrprtrj4 = djrprtrj3;
                BrWb7v ul9uLJUM5 = wu3fxQOM.ul9uLJUM(djrprtrj4, false);
                int YjE2wtb25 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS2);
                SLvc5Mh yzolvGg4 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik);
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(oeH2scV0n);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM5);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg4);
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(YjE2wtb25))) {
                    v9PYFr2V.rGxYDgGQl(YjE2wtb25, a9wpCYS2, YjE2wtb25, b4nhmkOZi3);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH4);
                hZG6iE910 = hZG6iE95;
                hZG6iE910.invoke(a9wpCYS2, Integer.valueOf((i3 >> 18) & 14));
                a9wpCYS2.VqSO4Lt(true);
                a9wpCYS2.VqSO4Lt(false);
            } else {
                hZG6iE910 = hZG6iE95;
                djrprtrj4 = djrprtrj3;
                a9wpCYS2.rinpGNjq6(2147196621);
                a9wpCYS2.VqSO4Lt(false);
            }
            if (hZG6iE96 != null) {
                a9wpCYS2.rinpGNjq6(2147239866);
                xxxBs8 qLct9R1Ik2 = MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.v1apS(K1RHrz.AAWjF6fH(androidx.compose.ui.layout.MediaCodec_X5PRUel.ezDzCv6(ag92vGOx1, "Suffix"), 24.0f, TimelineKeyframeEngine.ezDzCv6, 2), 3), 2.0f, TimelineKeyframeEngine.ezDzCv6, f2, TimelineKeyframeEngine.ezDzCv6, 10);
                BrWb7v ul9uLJUM6 = wu3fxQOM.ul9uLJUM(djrprtrj4, false);
                int YjE2wtb26 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS2);
                SLvc5Mh yzolvGg5 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik2);
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(oeH2scV0n);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM6);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg5);
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(YjE2wtb26))) {
                    v9PYFr2V.rGxYDgGQl(YjE2wtb26, a9wpCYS2, YjE2wtb26, b4nhmkOZi3);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH5);
                hZG6iE911 = hZG6iE96;
                hZG6iE911.invoke(a9wpCYS2, Integer.valueOf((i3 >> 21) & 14));
                a9wpCYS2.VqSO4Lt(true);
                a9wpCYS2.VqSO4Lt(false);
            } else {
                hZG6iE911 = hZG6iE96;
                a9wpCYS2.rinpGNjq6(-2147401651);
                a9wpCYS2.VqSO4Lt(false);
            }
            xxxBs8 qLct9R1Ik3 = MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.v1apS(K1RHrz.AAWjF6fH(ag92vGOx1, 24.0f, TimelineKeyframeEngine.ezDzCv6, 2), 3), hZG6iE910 == null ? f6 : TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, hZG6iE911 == null ? f2 : TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 10);
            if (gDlMcAC != null) {
                a9wpCYS2.rinpGNjq6(-2147031666);
                gDlMcAC2 = gDlMcAC;
                gDlMcAC2.whjgU(androidx.compose.ui.layout.MediaCodec_X5PRUel.ezDzCv6(ag92vGOx1, "Hint").l844Z(qLct9R1Ik3), a9wpCYS2, Integer.valueOf((i3 >> 3) & Token.DOT));
                a9wpCYS2.VqSO4Lt(false);
            } else {
                gDlMcAC2 = gDlMcAC;
                a9wpCYS2.rinpGNjq6(-2146940371);
                a9wpCYS2.VqSO4Lt(false);
            }
            xxxBs8 l844Z4 = androidx.compose.ui.layout.MediaCodec_X5PRUel.ezDzCv6(ag92vGOx1, "TextField").l844Z(qLct9R1Ik3);
            BrWb7v ul9uLJUM7 = wu3fxQOM.ul9uLJUM(djrprtrj4, true);
            int YjE2wtb27 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS2);
            SLvc5Mh yzolvGg6 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH6 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, l844Z4);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM7);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg6);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(YjE2wtb27))) {
                v9PYFr2V.rGxYDgGQl(YjE2wtb27, a9wpCYS2, YjE2wtb27, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH6);
            v9PYFr2V.O6GpiiET((i3 >> 3) & 14, hZG6iE9, a9wpCYS2, true);
            if (hZG6iE92 != null) {
                a9wpCYS2.rinpGNjq6(-2146287790);
                if (i5 != 4) {
                    if ((UI_i9 & 8) != 0) {
                        obj2 = yngkbr;
                    } else {
                        obj2 = yngkbr;
                    }
                    z5 = false;
                    NypfFTf = a9wpCYS2.NypfFTf();
                    if (!z5 || NypfFTf == obj) {
                        NypfFTf = new GLRender_N2FX9(15, obj2);
                        a9wpCYS2.IlzY9q(NypfFTf);
                    }
                    xxxBs8 l844Z5 = androidx.compose.ui.layout.MediaCodec_X5PRUel.ezDzCv6(K1RHrz.v1apS(androidx.compose.ui.layout.MediaCodec_X5PRUel.whjgU(ag92vGOx1, new PoseTrack_YaAnWTbN(12, (OeH2scV0n) NypfFTf)), 3), "Label").l844Z(ag92vGOx1);
                    BrWb7v ul9uLJUM8 = wu3fxQOM.ul9uLJUM(djrprtrj4, false);
                    YjE2wtb2 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS2);
                    SLvc5Mh yzolvGg7 = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH7 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, l844Z5);
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.tbvUv();
                    } else {
                        a9wpCYS2.ETXmI(oeH2scV0n);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM8);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg7);
                    if (!a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(YjE2wtb2))) {
                        v9PYFr2V.rGxYDgGQl(YjE2wtb2, a9wpCYS2, YjE2wtb2, b4nhmkOZi3);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH7);
                    hZG6iE99 = hZG6iE92;
                    hZG6iE99.invoke(a9wpCYS2, Integer.valueOf((i3 >> 9) & 14));
                    a9wpCYS2.VqSO4Lt(true);
                    a9wpCYS2.VqSO4Lt(false);
                } else {
                    obj2 = yngkbr;
                }
                z5 = true;
                NypfFTf = a9wpCYS2.NypfFTf();
                if (!z5) {
                }
                NypfFTf = new GLRender_N2FX9(15, obj2);
                a9wpCYS2.IlzY9q(NypfFTf);
                xxxBs8 l844Z52 = androidx.compose.ui.layout.MediaCodec_X5PRUel.ezDzCv6(K1RHrz.v1apS(androidx.compose.ui.layout.MediaCodec_X5PRUel.whjgU(ag92vGOx1, new PoseTrack_YaAnWTbN(12, (OeH2scV0n) NypfFTf)), 3), "Label").l844Z(ag92vGOx1);
                BrWb7v ul9uLJUM82 = wu3fxQOM.ul9uLJUM(djrprtrj4, false);
                YjE2wtb2 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS2);
                SLvc5Mh yzolvGg72 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH72 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, l844Z52);
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM82);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg72);
                if (!a9wpCYS2.w1oFEcp8) {
                }
                v9PYFr2V.rGxYDgGQl(YjE2wtb2, a9wpCYS2, YjE2wtb2, b4nhmkOZi3);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH72);
                hZG6iE99 = hZG6iE92;
                hZG6iE99.invoke(a9wpCYS2, Integer.valueOf((i3 >> 9) & 14));
                a9wpCYS2.VqSO4Lt(true);
                a9wpCYS2.VqSO4Lt(false);
            } else {
                hZG6iE99 = hZG6iE92;
                a9wpCYS2.rinpGNjq6(-2145892819);
                a9wpCYS2.VqSO4Lt(false);
            }
            if (hZG6iE97 != null) {
                a9wpCYS2.rinpGNjq6(-2145844304);
                xxxBs8 yzolvGg8 = MediaCodec_X5PRUel.yzolvGg(K1RHrz.v1apS(K1RHrz.AAWjF6fH(androidx.compose.ui.layout.MediaCodec_X5PRUel.ezDzCv6(ag92vGOx1, "Supporting"), 16.0f, TimelineKeyframeEngine.ezDzCv6, 2), 3), new Avma1e(16.0f, 4.0f, 16.0f, TimelineKeyframeEngine.ezDzCv6));
                BrWb7v ul9uLJUM9 = wu3fxQOM.ul9uLJUM(djrprtrj4, false);
                int YjE2wtb28 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS2);
                SLvc5Mh yzolvGg9 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH8 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, yzolvGg8);
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(oeH2scV0n);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM9);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg9);
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(YjE2wtb28))) {
                    v9PYFr2V.rGxYDgGQl(YjE2wtb28, a9wpCYS2, YjE2wtb28, b4nhmkOZi3);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH8);
                hZG6iE98 = hZG6iE97;
                hZG6iE98.invoke(a9wpCYS2, Integer.valueOf((UI_i9 >> 9) & 14));
                Ads_z4 = true;
                a9wpCYS2.VqSO4Lt(true);
                a9wpCYS2.VqSO4Lt(false);
            } else {
                hZG6iE98 = hZG6iE97;
                Ads_z4 = true;
                a9wpCYS2.rinpGNjq6(-2145508915);
                a9wpCYS2.VqSO4Lt(false);
            }
            a9wpCYS2.VqSO4Lt(Ads_z4);
        } else {
            hZG6iE98 = hZG6iE97;
            gDlMcAC2 = gDlMcAC;
            hZG6iE99 = hZG6iE92;
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            final HZG6iE9 hZG6iE912 = hZG6iE99;
            final zFzmRRpJ zfzmrrpj3 = zfzmrrpj2;
            final GDlMcAC gDlMcAC3 = gDlMcAC2;
            final HZG6iE9 hZG6iE913 = hZG6iE98;
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: h2gr0oB
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int YjE2wtb29 = PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1);
                    int YjE2wtb210 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2);
                    EffectDef_IbZHUkiv.yzolvGg(HZG6iE9.this, gDlMcAC3, hZG6iE912, hZG6iE93, hZG6iE94, hZG6iE95, hZG6iE911, Ads_z, yri8mjhjx, yngkbr, dlg4i, i5TUgJER, hZG6iE913, zfzmrrpj3, (PoseTrack_A9wpCYS) obj4, YjE2wtb29, YjE2wtb210);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public abstract gcgsiH BeCsUfuE(DS6rMk dS6rMk);

    public abstract void QsFrG(it9ld1Tm it9ld1tm, Thread thread);

    public abstract boolean YjE2wtb2(jDmW6C1 jdmw6c1, Object obj, Object obj2);

    public abstract it9ld1Tm jFnKp(DS6rMk dS6rMk);

    public abstract void vm8bbaTX(it9ld1Tm it9ld1tm, it9ld1Tm it9ld1tm2);

    public abstract boolean wDcZsq(jDmW6C1 jdmw6c1, it9ld1Tm it9ld1tm, it9ld1Tm it9ld1tm2);

    public abstract boolean wG8XtF(jDmW6C1 jdmw6c1, gcgsiH gcgsih, gcgsiH gcgsih2);
}
