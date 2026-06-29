package com.lolaspeak.lolaspeak.modules.episodeinfo.adapters;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.EpisodeInfoRecyclerRowBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.StringRandomizer;
import com.lolaspeak.lolaspeak.modules.episodeinfo.model.EpisodeInfoItem;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EpisodeInfoButtonViewHolder.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0014\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodeinfo/adapters/EpisodeInfoButtonViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/EpisodeInfoRecyclerRowBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/EpisodeInfoRecyclerRowBinding;)V", "expanded", "", "expandable", "item", "Lcom/lolaspeak/lolaspeak/modules/episodeinfo/model/EpisodeInfoItem;", "normalBackground", "Landroid/graphics/drawable/Drawable;", "activeBackground", "configure", "", "setOnClickListener", "listener", "Lkotlin/Function0;", "changeExpandState", "expand", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EpisodeInfoButtonViewHolder extends RecyclerView.ViewHolder {
    private final Drawable activeBackground;
    private final EpisodeInfoRecyclerRowBinding binding;
    private boolean expandable;
    private boolean expanded;
    private EpisodeInfoItem item;
    private final Drawable normalBackground;

    /* compiled from: EpisodeInfoButtonViewHolder.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EpisodeInfoItem.ButtonState.values().length];
            try {
                iArr[EpisodeInfoItem.ButtonState.DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EpisodeInfoItem.ButtonState.ENABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EpisodeInfoItem.ButtonState.ACTIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EpisodeInfoItem.ButtonState.COMPLETED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpisodeInfoButtonViewHolder(EpisodeInfoRecyclerRowBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.normalBackground = BackgroundFactory.secondaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null);
        BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
        Context context2 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.activeBackground = BackgroundFactory.highlightedButton$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null);
    }

    public final void configure(EpisodeInfoItem item) {
        Context context;
        int i;
        Context context2;
        int i2;
        String random;
        String str;
        String random2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(item, "item");
        this.item = item;
        EpisodeInfoRecyclerRowBinding episodeInfoRecyclerRowBinding = this.binding;
        episodeInfoRecyclerRowBinding.progressPercentPreview.setText("");
        episodeInfoRecyclerRowBinding.progressPercent.setText("");
        episodeInfoRecyclerRowBinding.progress.setProgress(0);
        this.expandable = item.getState() != EpisodeInfoItem.ButtonState.DISABLED;
        episodeInfoRecyclerRowBinding.icon.setImageResource(item.getType().getIcon());
        episodeInfoRecyclerRowBinding.icon.setColorFilter(ContextCompat.getColor(episodeInfoRecyclerRowBinding.getRoot().getContext(), item.getState().getTitleColor()));
        episodeInfoRecyclerRowBinding.titleLabel.setText(episodeInfoRecyclerRowBinding.getRoot().getResources().getString(item.getType().getTitle()));
        episodeInfoRecyclerRowBinding.titleLabel.setTextColor(ContextCompat.getColor(episodeInfoRecyclerRowBinding.getRoot().getContext(), item.getState().getTitleColor()));
        episodeInfoRecyclerRowBinding.chevron.setVisibility(this.expandable ? 0 : 8);
        episodeInfoRecyclerRowBinding.container.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.episodeinfo.adapters.EpisodeInfoButtonViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EpisodeInfoButtonViewHolder.configure$lambda$0$0(EpisodeInfoButtonViewHolder.this, view);
            }
        });
        Integer percent = item.getPercent();
        if (percent != null) {
            int intValue = percent.intValue();
            Resources resources = episodeInfoRecyclerRowBinding.getRoot().getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            String sb = (ResourcesExtKt.isRtl(resources) ? new StringBuilder("%").append(intValue) : new StringBuilder().append(intValue).append("%")).toString();
            episodeInfoRecyclerRowBinding.progressPercentPreview.setText(sb);
            episodeInfoRecyclerRowBinding.progressPercent.setText(sb);
            episodeInfoRecyclerRowBinding.progress.setProgress(intValue);
        }
        if (item.getType() == EpisodeInfoItem.ButtonType.TIPS && item.getState() != EpisodeInfoItem.ButtonState.DISABLED) {
            Integer tipsCount = item.getTipsCount();
            if ((tipsCount != null ? tipsCount.intValue() : 0) > 0) {
                TextView textView = episodeInfoRecyclerRowBinding.progressPercentPreview;
                Resources resources2 = episodeInfoRecyclerRowBinding.getRoot().getResources();
                Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
                textView.setText(ResourcesExtKt.isRtl(resources2) ? item.getTipsCount() + DomExceptionUtils.SEPARATOR + item.getTipsWithProgress() : item.getTipsWithProgress() + DomExceptionUtils.SEPARATOR + item.getTipsCount());
            }
        }
        TextView textView2 = episodeInfoRecyclerRowBinding.progressPercentPreview;
        Integer percent2 = item.getPercent();
        if ((percent2 != null ? percent2.intValue() : 0) >= 80 || item.getType() != EpisodeInfoItem.ButtonType.ACTION) {
            context = episodeInfoRecyclerRowBinding.getRoot().getContext();
            i = R.color.text_label07;
        } else {
            context = episodeInfoRecyclerRowBinding.getRoot().getContext();
            i = R.color.warnings_red;
        }
        textView2.setTextColor(context.getColor(i));
        TextView textView3 = episodeInfoRecyclerRowBinding.progressPercent;
        Integer percent3 = item.getPercent();
        if ((percent3 != null ? percent3.intValue() : 0) >= 80 || item.getType() != EpisodeInfoItem.ButtonType.ACTION) {
            context2 = episodeInfoRecyclerRowBinding.getRoot().getContext();
            i2 = R.color.text_label01;
        } else {
            context2 = episodeInfoRecyclerRowBinding.getRoot().getContext();
            i2 = R.color.warnings_red;
        }
        textView3.setTextColor(context2.getColor(i2));
        if (item.getPercent() == null) {
            episodeInfoRecyclerRowBinding.descriptionActive.setText(episodeInfoRecyclerRowBinding.getRoot().getResources().getString(item.getType().getDefaultDescription()));
            episodeInfoRecyclerRowBinding.descriptionCompleted.setText("");
        } else {
            episodeInfoRecyclerRowBinding.descriptionActive.setText("");
            TextView textView4 = episodeInfoRecyclerRowBinding.descriptionCompleted;
            if (item.getType() == EpisodeInfoItem.ButtonType.PRONUNCIATION) {
                if (item.getPercent().intValue() < 30) {
                    random2 = StringRandomizer.getRandom(episodeInfoRecyclerRowBinding.getRoot().getResources().getStringArray(R.array.screen_pronunciation_score_text_level_1));
                } else if (item.getPercent().intValue() < 70) {
                    random2 = StringRandomizer.getRandom(episodeInfoRecyclerRowBinding.getRoot().getResources().getStringArray(R.array.screen_pronunciation_score_text_level_2));
                } else {
                    random2 = StringRandomizer.getRandom(episodeInfoRecyclerRowBinding.getRoot().getResources().getStringArray(R.array.screen_pronunciation_score_text_level_3));
                }
                str = random2;
            } else {
                if (item.getPercent().intValue() < 80) {
                    if (item.getType() == EpisodeInfoItem.ButtonType.TRAINING) {
                        random = StringRandomizer.getRandom(episodeInfoRecyclerRowBinding.getRoot().getResources().getStringArray(R.array.episode_info_practice_failure));
                    } else {
                        random = StringRandomizer.getRandom(episodeInfoRecyclerRowBinding.getRoot().getResources().getStringArray(R.array.episode_info_oscar_failure));
                    }
                } else if (item.getType() == EpisodeInfoItem.ButtonType.TRAINING) {
                    random = StringRandomizer.getRandom(episodeInfoRecyclerRowBinding.getRoot().getResources().getStringArray(R.array.episode_info_practice_success));
                } else {
                    random = StringRandomizer.getRandom(episodeInfoRecyclerRowBinding.getRoot().getResources().getStringArray(R.array.episode_info_oscar_success));
                }
                str = random;
            }
            textView4.setText(str);
        }
        episodeInfoRecyclerRowBinding.status.setImageResource(item.getState().getIcon());
        episodeInfoRecyclerRowBinding.topLine.setVisibility(item.getType() == EpisodeInfoItem.ButtonType.TRAINING ? 8 : 0);
        episodeInfoRecyclerRowBinding.bottomLine.setVisibility(item.getType() != EpisodeInfoItem.ButtonType.ACTION ? 0 : 8);
        View view = episodeInfoRecyclerRowBinding.topLine;
        if (item.getState() == EpisodeInfoItem.ButtonState.COMPLETED) {
            if (item.getPrevItemState() == EpisodeInfoItem.ButtonState.COMPLETED) {
                i3 = R.color.interface_int01;
            } else if (item.getPrevItemState() == EpisodeInfoItem.ButtonState.ACTIVE || item.getPrevItemState() == EpisodeInfoItem.ButtonState.ENABLED) {
                i3 = R.color.dark_blue_border_solid;
            } else {
                i3 = R.color.semitransparent_blue_grey;
            }
        } else if (item.getState() == EpisodeInfoItem.ButtonState.ACTIVE || item.getState() == EpisodeInfoItem.ButtonState.ENABLED) {
            if (item.getPrevItemState() == EpisodeInfoItem.ButtonState.DISABLED) {
                i3 = R.color.semitransparent_blue_grey;
            } else {
                i3 = R.color.dark_blue_border_solid;
            }
        } else {
            i3 = R.color.semitransparent_blue_grey;
        }
        view.setBackgroundResource(i3);
        View view2 = episodeInfoRecyclerRowBinding.bottomLine;
        if (item.getState() == EpisodeInfoItem.ButtonState.COMPLETED) {
            if (item.getNextItemState() == EpisodeInfoItem.ButtonState.COMPLETED) {
                i4 = R.color.interface_int01;
            } else if (item.getNextItemState() == EpisodeInfoItem.ButtonState.ACTIVE || item.getNextItemState() == EpisodeInfoItem.ButtonState.ENABLED) {
                i4 = R.color.dark_blue_border_solid;
            } else {
                i4 = R.color.semitransparent_blue_grey;
            }
        } else if (item.getState() == EpisodeInfoItem.ButtonState.ACTIVE || item.getState() == EpisodeInfoItem.ButtonState.ENABLED) {
            if (item.getNextItemState() == EpisodeInfoItem.ButtonState.DISABLED) {
                i4 = R.color.semitransparent_blue_grey;
            } else {
                i4 = R.color.dark_blue_border_solid;
            }
        } else {
            i4 = R.color.semitransparent_blue_grey;
        }
        view2.setBackgroundResource(i4);
        episodeInfoRecyclerRowBinding.backgroundImage.setImageResource(item.getType().getBackgroundImage());
        changeExpandState(item.getState() == EpisodeInfoItem.ButtonState.ACTIVE);
        int i5 = WhenMappings.$EnumSwitchMapping$0[item.getState().ordinal()];
        if (i5 == 1) {
            episodeInfoRecyclerRowBinding.container.setBackgroundResource(R.drawable.bg_episode_info_disabled);
        } else if (i5 == 2) {
            episodeInfoRecyclerRowBinding.container.setBackground(this.normalBackground);
        } else if (i5 == 3) {
            episodeInfoRecyclerRowBinding.container.setBackground(this.activeBackground);
        } else {
            if (i5 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            episodeInfoRecyclerRowBinding.container.setBackground(this.normalBackground);
        }
        episodeInfoRecyclerRowBinding.arrowIcon.setImageResource(item.getState().getArrowIcon());
        if (item.getType() == EpisodeInfoItem.ButtonType.TIPS) {
            episodeInfoRecyclerRowBinding.getRoot().setId(999);
        } else {
            episodeInfoRecyclerRowBinding.getRoot().setId(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configure$lambda$0$0(EpisodeInfoButtonViewHolder episodeInfoButtonViewHolder, View view) {
        if (episodeInfoButtonViewHolder.expandable) {
            episodeInfoButtonViewHolder.changeExpandState(!episodeInfoButtonViewHolder.expanded);
        }
    }

    public final void setOnClickListener(final Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.binding.expandedInfo.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.episodeinfo.adapters.EpisodeInfoButtonViewHolder$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function0.this.invoke();
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
    
        if (r1.getTipsCount() != null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007d, code lost:
    
        if (r1.getPercent() != null) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void changeExpandState(boolean r5) {
        /*
            r4 = this;
            boolean r0 = r4.expandable
            if (r0 != 0) goto L6
            if (r5 != 0) goto La
        L6:
            com.lolaspeak.lolaspeak.modules.episodeinfo.model.EpisodeInfoItem r0 = r4.item
            if (r0 != 0) goto Lb
        La:
            return
        Lb:
            r4.expanded = r5
            com.lolaspeak.lolaspeak.databinding.EpisodeInfoRecyclerRowBinding r5 = r4.binding
            android.widget.LinearLayout r0 = r5.expandedInfo
            boolean r1 = r4.expanded
            r2 = 0
            r3 = 8
            if (r1 == 0) goto L1a
            r1 = r2
            goto L1b
        L1a:
            r1 = r3
        L1b:
            r0.setVisibility(r1)
            android.widget.ImageView r0 = r5.backgroundImage
            boolean r1 = r4.expanded
            if (r1 == 0) goto L31
            com.lolaspeak.lolaspeak.modules.episodeinfo.model.EpisodeInfoItem r1 = r4.item
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Integer r1 = r1.getPercent()
            if (r1 != 0) goto L31
            r1 = r2
            goto L32
        L31:
            r1 = r3
        L32:
            r0.setVisibility(r1)
            android.widget.TextView r0 = r5.descriptionActive
            boolean r1 = r4.expanded
            if (r1 == 0) goto L48
            com.lolaspeak.lolaspeak.modules.episodeinfo.model.EpisodeInfoItem r1 = r4.item
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Integer r1 = r1.getPercent()
            if (r1 != 0) goto L48
            r1 = r2
            goto L49
        L48:
            r1 = r3
        L49:
            r0.setVisibility(r1)
            android.widget.TextView r0 = r5.progressPercentPreview
            boolean r1 = r4.expanded
            if (r1 != 0) goto L6a
            com.lolaspeak.lolaspeak.modules.episodeinfo.model.EpisodeInfoItem r1 = r4.item
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Integer r1 = r1.getPercent()
            if (r1 != 0) goto L68
            com.lolaspeak.lolaspeak.modules.episodeinfo.model.EpisodeInfoItem r1 = r4.item
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Integer r1 = r1.getTipsCount()
            if (r1 == 0) goto L6a
        L68:
            r1 = r2
            goto L6b
        L6a:
            r1 = r3
        L6b:
            r0.setVisibility(r1)
            android.widget.FrameLayout r0 = r5.progressContainer
            boolean r1 = r4.expanded
            if (r1 == 0) goto L80
            com.lolaspeak.lolaspeak.modules.episodeinfo.model.EpisodeInfoItem r1 = r4.item
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Integer r1 = r1.getPercent()
            if (r1 == 0) goto L80
            goto L81
        L80:
            r2 = r3
        L81:
            r0.setVisibility(r2)
            android.widget.ImageView r5 = r5.chevron
            boolean r4 = r4.expanded
            if (r4 == 0) goto L8d
            r4 = 1127481344(0x43340000, float:180.0)
            goto L8e
        L8d:
            r4 = 0
        L8e:
            r5.setRotation(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.episodeinfo.adapters.EpisodeInfoButtonViewHolder.changeExpandState(boolean):void");
    }
}
