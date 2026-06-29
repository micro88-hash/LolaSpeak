package com.lolaspeak.lolaspeak.modules.readingchats.interactor;

import com.danikula.videocache.HttpProxyCacheServer;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPartnerItem;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPreviewItem;
import com.lolaspeak.lolaspeak.modules.readingchats.networking.ReadingChatsNetworkingInput;
import com.lolaspeak.lolaspeak.modules.readingchats.presenter.ReadingChatsPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPartner;
import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPreview;
import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPreviewProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: ReadingChatsInteractor.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B?\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0016J\b\u0010 \u001a\u00020\u001eH\u0016J\b\u0010!\u001a\u00020\u001eH\u0002J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0016H\u0002J\u0010\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020#H\u0016J\b\u0010&\u001a\u00020\u001eH\u0016J\b\u0010'\u001a\u00020\u001eH\u0002J\u0010\u0010(\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020\u0019H\u0016J\u0018\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0016J\u0010\u0010/\u001a\u00020\u00192\u0006\u00100\u001a\u00020.H\u0002J\u0010\u00101\u001a\u00020\u001e2\u0006\u00102\u001a\u00020.H\u0002J\b\u00103\u001a\u00020\u001eH\u0002J\b\u00104\u001a\u00020\u001eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u00105\u001a\u000206X\u0096\u0005¢\u0006\u0006\u001a\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchats/interactor/ReadingChatsInteractor;", "Lcom/lolaspeak/lolaspeak/modules/readingchats/interactor/ReadingChatsInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/readingchats/presenter/ReadingChatsPresenterInput;", "networking", "Lcom/lolaspeak/lolaspeak/modules/readingchats/networking/ReadingChatsNetworkingInput;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "leaderboardMyXpService", "Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "proxy", "Lcom/danikula/videocache/HttpProxyCacheServer;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/readingchats/presenter/ReadingChatsPresenterInput;Lcom/lolaspeak/lolaspeak/modules/readingchats/networking/ReadingChatsNetworkingInput;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;Lcom/lolaspeak/lolaspeak/services/leaderboard/LeaderboardMyXpServiceInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/danikula/videocache/HttpProxyCacheServer;)V", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "readingChatPartners", "", "Lcom/lolaspeak/lolaspeak/networking/model/speak/ReadingChatPartner;", "selectedPartnerId", "", "selectedChatId", "completedNormalChatsCount", "completedGuidedChatsCount", "updateChats", "", "close", "onResume", "checkXpChange", "getChatPartners", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatPartnerItem;", "selectChatPartner", "chatPartner", "startSelectedChat", "showPaywall", "setSelectedChatId", "position", "setSelectedChatDifficulty", "chatDifficulty", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;", "userInvoked", "", "getCompletedChatsCount", "isGuidedSpeaking", "showSelectedPartnerData", "animateChatPreviews", "updateStartChatButton", "requestChatDifficultySelector", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ReadingChatsInteractor implements ReadingChatsInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private int completedGuidedChatsCount;
    private int completedNormalChatsCount;
    private final LeaderboardMyXpServiceInput leaderboardMyXpService;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final ReadingChatsNetworkingInput networking;
    private final PaywallServiceInput paywallService;
    private final ReadingChatsPresenterInput presenter;
    private final HttpProxyCacheServer proxy;
    private List<ReadingChatPartner> readingChatPartners;
    private int selectedChatId;
    private int selectedPartnerId;
    private final UserInput user;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public ReadingChatsInteractor(ReadingChatsPresenterInput presenter, ReadingChatsNetworkingInput networking, PaywallServiceInput paywallService, LeaderboardMyXpServiceInput leaderboardMyXpService, LocalStorageInput localStorage, MixpanelAnalyticsInput mixpanelAnalytics, HttpProxyCacheServer proxy) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(networking, "networking");
        Intrinsics.checkNotNullParameter(paywallService, "paywallService");
        Intrinsics.checkNotNullParameter(leaderboardMyXpService, "leaderboardMyXpService");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.networking = networking;
        this.paywallService = paywallService;
        this.leaderboardMyXpService = leaderboardMyXpService;
        this.localStorage = localStorage;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.proxy = proxy;
        this.user = new User();
        this.readingChatPartners = CollectionsKt.emptyList();
        this.completedNormalChatsCount = -1;
        this.completedGuidedChatsCount = -1;
    }

    private final void updateChats() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new ReadingChatsInteractor$updateChats$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractorInput
    public void close() {
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractorInput
    public void onResume() {
        this.mixpanelAnalytics.SPEAK_READING_CHATS_VIEW();
        updateChats();
        checkXpChange();
    }

    private final void checkXpChange() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new ReadingChatsInteractor$checkXpChange$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ChatPartnerItem> getChatPartners() {
        Object obj;
        Object obj2;
        List<ChatPreviewItem> chats;
        List<ReadingChatPartner> list = this.readingChatPartners;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new ChatPartnerItem((ReadingChatPartner) it.next()));
        }
        List<ChatPartnerItem> mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        List<ChatPartnerItem> list2 = mutableList;
        Iterator<T> it2 = list2.iterator();
        while (true) {
            obj = null;
            if (!it2.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it2.next();
            if (((ChatPartnerItem) obj2).getId() == this.selectedPartnerId) {
                break;
            }
        }
        ChatPartnerItem chatPartnerItem = (ChatPartnerItem) obj2;
        if (chatPartnerItem != null) {
            chatPartnerItem.setSelected(true);
        }
        Iterator<T> it3 = list2.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next = it3.next();
            if (((ChatPartnerItem) next).getSelected()) {
                obj = next;
                break;
            }
        }
        ChatPartnerItem chatPartnerItem2 = (ChatPartnerItem) obj;
        if (chatPartnerItem2 != null && (chats = chatPartnerItem2.getChats()) != null) {
            for (ChatPreviewItem chatPreviewItem : chats) {
                if (chatPreviewItem.getPreview().length() > 0) {
                    String proxyUrl = this.proxy.getProxyUrl(chatPreviewItem.getPreview());
                    Intrinsics.checkNotNullExpressionValue(proxyUrl, "getProxyUrl(...)");
                    chatPreviewItem.setPreview(proxyUrl);
                }
            }
        }
        return mutableList;
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractorInput
    public void selectChatPartner(ChatPartnerItem chatPartner) {
        Intrinsics.checkNotNullParameter(chatPartner, "chatPartner");
        if (this.selectedPartnerId != chatPartner.getId()) {
            int id = chatPartner.getId();
            this.selectedPartnerId = id;
            this.mixpanelAnalytics.SPEAK_READING_CHATS_PARTNER_TAP(id);
            this.presenter.presentChatPartners(getChatPartners());
            showSelectedPartnerData(true);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractorInput
    public void startSelectedChat() {
        Object obj;
        Object obj2;
        List<ReadingChatPreview> chats;
        if (this.selectedPartnerId != 0) {
            Iterator<T> it = this.readingChatPartners.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                } else {
                    obj2 = it.next();
                    if (((ReadingChatPartner) obj2).getId() == this.selectedPartnerId) {
                        break;
                    }
                }
            }
            ReadingChatPartner readingChatPartner = (ReadingChatPartner) obj2;
            if (this.selectedChatId == 0 || readingChatPartner == null || (chats = readingChatPartner.getChats()) == null) {
                return;
            }
            Iterator<T> it2 = chats.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (((ReadingChatPreview) next).getId() == this.selectedChatId) {
                    obj = next;
                    break;
                }
            }
            ReadingChatPreview readingChatPreview = (ReadingChatPreview) obj;
            if (readingChatPreview == null) {
                return;
            }
            if (readingChatPreview.getAvailable()) {
                this.presenter.presentChatPractice(this.selectedChatId, this.localStorage.getSelectedChatDifficulty().toString());
            } else {
                showPaywall();
            }
        }
    }

    private final void showPaywall() {
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        PaywallType paywallType = currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null;
        if (paywallType == null || paywallType == PaywallType.NONE) {
            return;
        }
        if (paywallType == PaywallType.WINBACK_OFFER) {
            this.presenter.presentWinbackOffer();
        } else {
            this.presenter.presentPaywall();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractorInput
    public void setSelectedChatId(int position) {
        ReadingChatPreview readingChatPreview;
        Object obj;
        List<ReadingChatPreview> chats;
        if (this.selectedPartnerId != 0) {
            Iterator<T> it = this.readingChatPartners.iterator();
            while (true) {
                readingChatPreview = null;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (((ReadingChatPartner) obj).getId() == this.selectedPartnerId) {
                        break;
                    }
                }
            }
            ReadingChatPartner readingChatPartner = (ReadingChatPartner) obj;
            if (readingChatPartner != null && (chats = readingChatPartner.getChats()) != null) {
                readingChatPreview = (ReadingChatPreview) CollectionsKt.getOrNull(chats, position);
            }
            if (readingChatPreview != null) {
                this.selectedChatId = readingChatPreview.getId();
                updateStartChatButton();
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractorInput
    public void setSelectedChatDifficulty(ChatDifficulty chatDifficulty, boolean userInvoked) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        if (userInvoked) {
            this.mixpanelAnalytics.SPEAK_READING_CHATS_DIFFICULTY_APPLY(chatDifficulty.toString());
        }
        this.localStorage.setSelectedChatDifficulty(chatDifficulty);
        this.presenter.presentSelectedChatDifficulty(chatDifficulty);
        updateStartChatButton();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCompletedChatsCount(boolean isGuidedSpeaking) {
        Object obj;
        List<ReadingChatPartner> list = this.readingChatPartners;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((ReadingChatPartner) it.next()).getChats());
        }
        ArrayList arrayList2 = arrayList;
        int i = 0;
        if ((arrayList2 instanceof Collection) && arrayList2.isEmpty()) {
            return 0;
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Iterator<T> it3 = ((ReadingChatPreview) it2.next()).getProgress().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it3.next();
                if (((ReadingChatPreviewProgress) obj).isGuidedSpeaking() == isGuidedSpeaking) {
                    break;
                }
            }
            ReadingChatPreviewProgress readingChatPreviewProgress = (ReadingChatPreviewProgress) obj;
            if (readingChatPreviewProgress != null && readingChatPreviewProgress.getCompleted() && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showSelectedPartnerData(boolean animateChatPreviews) {
        Object obj;
        if (this.selectedPartnerId != 0) {
            Iterator<T> it = this.readingChatPartners.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (((ReadingChatPartner) obj).getId() == this.selectedPartnerId) {
                        break;
                    }
                }
            }
            ReadingChatPartner readingChatPartner = (ReadingChatPartner) obj;
            if (readingChatPartner != null) {
                ReadingChatsPresenterInput readingChatsPresenterInput = this.presenter;
                List<ChatPreviewItem> chats = new ChatPartnerItem(readingChatPartner).getChats();
                ChatDifficulty selectedChatDifficulty = this.localStorage.getSelectedChatDifficulty();
                Intrinsics.checkNotNullExpressionValue(selectedChatDifficulty, "getSelectedChatDifficulty(...)");
                readingChatsPresenterInput.presentSelectedPartnerPreviews(chats, animateChatPreviews, selectedChatDifficulty);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateStartChatButton() {
        ReadingChatPreview readingChatPreview;
        Object obj;
        List<ReadingChatPreview> chats;
        if (this.selectedPartnerId != 0) {
            Iterator<T> it = this.readingChatPartners.iterator();
            while (true) {
                readingChatPreview = null;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (((ReadingChatPartner) obj).getId() == this.selectedPartnerId) {
                        break;
                    }
                }
            }
            ReadingChatPartner readingChatPartner = (ReadingChatPartner) obj;
            if (readingChatPartner != null && (chats = readingChatPartner.getChats()) != null) {
                Iterator<T> it2 = chats.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (((ReadingChatPreview) next).getId() == this.selectedChatId) {
                        readingChatPreview = next;
                        break;
                    }
                }
                readingChatPreview = readingChatPreview;
            }
            if (readingChatPreview != null) {
                ChatPreviewItem chatPreviewItem = new ChatPreviewItem(readingChatPreview);
                ReadingChatsPresenterInput readingChatsPresenterInput = this.presenter;
                boolean available = chatPreviewItem.getAvailable();
                ChatDifficulty selectedChatDifficulty = this.localStorage.getSelectedChatDifficulty();
                Intrinsics.checkNotNullExpressionValue(selectedChatDifficulty, "getSelectedChatDifficulty(...)");
                readingChatsPresenterInput.presentStartChatButton(available, chatPreviewItem.getIsStarted(selectedChatDifficulty));
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractorInput
    public void requestChatDifficultySelector() {
        this.mixpanelAnalytics.SPEAK_READING_CHATS_DIFFICULTY_VIEW();
        ReadingChatsPresenterInput readingChatsPresenterInput = this.presenter;
        ChatDifficulty selectedChatDifficulty = this.localStorage.getSelectedChatDifficulty();
        Intrinsics.checkNotNullExpressionValue(selectedChatDifficulty, "getSelectedChatDifficulty(...)");
        readingChatsPresenterInput.presentChatDifficultySelector(selectedChatDifficulty);
    }
}
