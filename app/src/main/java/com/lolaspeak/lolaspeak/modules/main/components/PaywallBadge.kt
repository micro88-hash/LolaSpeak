package com.lolaspeak.lolaspeak.modules.main.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.PaywallBadgeBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaywallBadge.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ.\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0007H\u0007J&\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0011R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/main/components/PaywallBadge;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/PaywallBadgeBinding;", "setData", "", "paywallType", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/PaywallType;", "trialAvailable", "", "expiresMillis", "", "discount", "updateTimer", "hours", "", "minutes", "seconds", "warning", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PaywallBadge extends FrameLayout {
    private final PaywallBadgeBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaywallBadge(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaywallBadge(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setData(PaywallType paywallType) {
        Intrinsics.checkNotNullParameter(paywallType, "paywallType");
        setData$default(this, paywallType, false, 0L, 0, 14, null);
    }

    public final void setData(PaywallType paywallType, boolean z) {
        Intrinsics.checkNotNullParameter(paywallType, "paywallType");
        setData$default(this, paywallType, z, 0L, 0, 12, null);
    }

    public final void setData(PaywallType paywallType, boolean z, long j) {
        Intrinsics.checkNotNullParameter(paywallType, "paywallType");
        setData$default(this, paywallType, z, j, 0, 8, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaywallBadge(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        PaywallBadgeBinding inflate = PaywallBadgeBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        inflate.getRoot().setBackground(BackgroundFactory.paywallBadge$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null));
    }

    public /* synthetic */ PaywallBadge(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static /* synthetic */ void setData$default(PaywallBadge paywallBadge, PaywallType paywallType, boolean z, long j, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            j = 0;
        }
        if ((i2 & 8) != 0) {
            i = 0;
        }
        paywallBadge.setData(paywallType, z, j, i);
    }

    public final void setData(PaywallType paywallType, boolean trialAvailable, long expiresMillis, int discount) {
        String string;
        Intrinsics.checkNotNullParameter(paywallType, "paywallType");
        PaywallBadgeBinding paywallBadgeBinding = this.binding;
        if (paywallType == PaywallType.SPECIAL_OFFER || paywallType == PaywallType.WINBACK_OFFER) {
            ImageView giftForYouImage = paywallBadgeBinding.giftForYouImage;
            Intrinsics.checkNotNullExpressionValue(giftForYouImage, "giftForYouImage");
            giftForYouImage.setVisibility(8);
            TextView giftForYouText = paywallBadgeBinding.giftForYouText;
            Intrinsics.checkNotNullExpressionValue(giftForYouText, "giftForYouText");
            giftForYouText.setVisibility(8);
            if (paywallType == PaywallType.WINBACK_OFFER) {
                string = getResources().getString(R.string.common_special_offer);
            } else {
                string = getResources().getString(R.string.banner_paywall_discount_offer, Integer.valueOf(discount));
            }
            Intrinsics.checkNotNull(string);
            if (expiresMillis != 0) {
                TextView badgeTextLeft = paywallBadgeBinding.badgeTextLeft;
                Intrinsics.checkNotNullExpressionValue(badgeTextLeft, "badgeTextLeft");
                badgeTextLeft.setVisibility(0);
                TextView timerTextView = paywallBadgeBinding.timerTextView;
                Intrinsics.checkNotNullExpressionValue(timerTextView, "timerTextView");
                timerTextView.setVisibility(0);
                View iconView = paywallBadgeBinding.iconView;
                Intrinsics.checkNotNullExpressionValue(iconView, "iconView");
                iconView.setVisibility(8);
                TextView badgeTextCenter = paywallBadgeBinding.badgeTextCenter;
                Intrinsics.checkNotNullExpressionValue(badgeTextCenter, "badgeTextCenter");
                badgeTextCenter.setVisibility(8);
                paywallBadgeBinding.badgeTextLeft.setText(string);
                return;
            }
            TextView timerTextView2 = paywallBadgeBinding.timerTextView;
            Intrinsics.checkNotNullExpressionValue(timerTextView2, "timerTextView");
            timerTextView2.setVisibility(8);
            TextView badgeTextLeft2 = paywallBadgeBinding.badgeTextLeft;
            Intrinsics.checkNotNullExpressionValue(badgeTextLeft2, "badgeTextLeft");
            badgeTextLeft2.setVisibility(8);
            View iconView2 = paywallBadgeBinding.iconView;
            Intrinsics.checkNotNullExpressionValue(iconView2, "iconView");
            iconView2.setVisibility(0);
            TextView badgeTextCenter2 = paywallBadgeBinding.badgeTextCenter;
            Intrinsics.checkNotNullExpressionValue(badgeTextCenter2, "badgeTextCenter");
            badgeTextCenter2.setVisibility(0);
            paywallBadgeBinding.iconView.setBackgroundResource(R.drawable.ic_crown);
            paywallBadgeBinding.badgeTextCenter.setText(string);
            return;
        }
        if (paywallType == PaywallType.BEST_OFFER) {
            TextView timerTextView3 = paywallBadgeBinding.timerTextView;
            Intrinsics.checkNotNullExpressionValue(timerTextView3, "timerTextView");
            timerTextView3.setVisibility(8);
            TextView badgeTextCenter3 = paywallBadgeBinding.badgeTextCenter;
            Intrinsics.checkNotNullExpressionValue(badgeTextCenter3, "badgeTextCenter");
            badgeTextCenter3.setVisibility(8);
            TextView badgeTextLeft3 = paywallBadgeBinding.badgeTextLeft;
            Intrinsics.checkNotNullExpressionValue(badgeTextLeft3, "badgeTextLeft");
            badgeTextLeft3.setVisibility(8);
            View iconView3 = paywallBadgeBinding.iconView;
            Intrinsics.checkNotNullExpressionValue(iconView3, "iconView");
            iconView3.setVisibility(8);
            ImageView giftForYouImage2 = paywallBadgeBinding.giftForYouImage;
            Intrinsics.checkNotNullExpressionValue(giftForYouImage2, "giftForYouImage");
            giftForYouImage2.setVisibility(0);
            TextView giftForYouText2 = paywallBadgeBinding.giftForYouText;
            Intrinsics.checkNotNullExpressionValue(giftForYouText2, "giftForYouText");
            giftForYouText2.setVisibility(0);
            return;
        }
        TextView timerTextView4 = paywallBadgeBinding.timerTextView;
        Intrinsics.checkNotNullExpressionValue(timerTextView4, "timerTextView");
        timerTextView4.setVisibility(8);
        ImageView giftForYouImage3 = paywallBadgeBinding.giftForYouImage;
        Intrinsics.checkNotNullExpressionValue(giftForYouImage3, "giftForYouImage");
        giftForYouImage3.setVisibility(8);
        TextView giftForYouText3 = paywallBadgeBinding.giftForYouText;
        Intrinsics.checkNotNullExpressionValue(giftForYouText3, "giftForYouText");
        giftForYouText3.setVisibility(8);
        TextView badgeTextLeft4 = paywallBadgeBinding.badgeTextLeft;
        Intrinsics.checkNotNullExpressionValue(badgeTextLeft4, "badgeTextLeft");
        badgeTextLeft4.setVisibility(8);
        View iconView4 = paywallBadgeBinding.iconView;
        Intrinsics.checkNotNullExpressionValue(iconView4, "iconView");
        iconView4.setVisibility(0);
        TextView badgeTextCenter4 = paywallBadgeBinding.badgeTextCenter;
        Intrinsics.checkNotNullExpressionValue(badgeTextCenter4, "badgeTextCenter");
        badgeTextCenter4.setVisibility(0);
        if (trialAvailable) {
            paywallBadgeBinding.iconView.setBackgroundResource(R.drawable.ic_rocket);
            paywallBadgeBinding.badgeTextCenter.setText(R.string.banner_paywall_free_trial);
        } else {
            paywallBadgeBinding.iconView.setBackgroundResource(R.drawable.ic_crown);
            paywallBadgeBinding.badgeTextCenter.setText(R.string.banner_paywall_unlimited_access);
        }
    }

    public final void updateTimer(String hours, String minutes, String seconds, boolean warning) {
        String str;
        int i;
        Intrinsics.checkNotNullParameter(hours, "hours");
        Intrinsics.checkNotNullParameter(minutes, "minutes");
        Intrinsics.checkNotNullParameter(seconds, "seconds");
        TextView textView = this.binding.timerTextView;
        if (Intrinsics.areEqual(hours, "00")) {
            str = minutes + " : " + seconds;
        } else {
            str = hours + " : " + minutes + " : " + seconds;
        }
        textView.setText(str);
        Context context = getContext();
        if (warning) {
            i = R.color.warnings_red;
        } else {
            i = R.color.text_label02;
        }
        this.binding.timerTextView.setTextColor(context.getColor(i));
    }
}
