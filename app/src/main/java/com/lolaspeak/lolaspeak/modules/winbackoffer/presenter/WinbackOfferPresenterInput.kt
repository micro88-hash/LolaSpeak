package com.lolaspeak.lolaspeak.modules.winbackoffer.presenter;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem;
import java.util.List;
import kotlin.Metadata;

/* compiled from: WinbackOfferPresenterInput.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0016\u0010\u0005\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000bH&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\b\u0010\u0015\u001a\u00020\u0003H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0018H&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001dH&J\b\u0010\u001e\u001a\u00020\u0003H&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0018H&¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/winbackoffer/presenter/WinbackOfferPresenterInput;", "", "close", "", "presentFeedbackScreen", "presentCancellationReasons", "reasons", "", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReasonItem;", "presentFeedbackNextButtonState", "enabled", "", "presentSubscriptionScreen", "presentOnlyOffer", "presentLoaderState", "visible", "presentPrivacyPolicy", "presentTermsAndConditions", "presentDiscountImage", "discount", "", "presentDiscountImageAnimation", "presentFullPrice", "price", "", "presentPricePerWeek", "pricePerWeek", "presentOfferTimer", "expiresMillis", "", "presentGratitudeBanner", "presentSuccessScreen", "successVideoUrl", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WinbackOfferPresenterInput {
    void close();

    void presentCancellationReasons(List<UserComplaintReasonItem> reasons);

    void presentDiscountImage(int discount);

    void presentDiscountImageAnimation();

    void presentFeedbackNextButtonState(boolean enabled);

    void presentFeedbackScreen();

    void presentFullPrice(String price);

    void presentGratitudeBanner();

    void presentLoaderState(boolean visible);

    void presentOfferTimer(long expiresMillis);

    void presentOnlyOffer();

    void presentPricePerWeek(String pricePerWeek);

    void presentPrivacyPolicy();

    void presentSubscriptionScreen();

    void presentSuccessScreen(String successVideoUrl);

    void presentTermsAndConditions();
}
