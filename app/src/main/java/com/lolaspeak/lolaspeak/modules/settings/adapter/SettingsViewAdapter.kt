package com.lolaspeak.lolaspeak.modules.settings.adapter

import android.animation.ObjectAnimator
import android.content.Context
import android.content.res.Resources
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CompoundButton
import android.widget.EditText
import android.widget.NumberPicker
import android.widget.TextView
import android.widget.TimePicker
import androidx.recyclerview.widget.RecyclerView
import com.facebook.appevents.AppEventsConstants
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.SettingCellAuthorizationBinding
import com.lolaspeak.lolaspeak.databinding.SettingCellButtonBinding
import com.lolaspeak.lolaspeak.databinding.SettingCellNotificationBinding
import com.lolaspeak.lolaspeak.databinding.SettingCellToggleButtonBinding
import com.lolaspeak.lolaspeak.databinding.SettingCellVersionBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsItem
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime
import com.revenuecat.purchases.common.Constants
import java.util.Iterator
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
class SettingsViewAdapter {
    private var xi: ,
    private val data: List<SettingsItem>
    private val listener: Listener
    private val packageName: String
    fun SettingsViewAdapter(data: List<SettingsItem>, packageName: String, listener: Listener): public {
        data = data
        packageName = packageName
        listener = listener
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val from: LayoutInflater = LayoutInflater.from(parent.getContext())
        if (viewType == SettingsItem.ItemType.AUTHORIZATION.getIntValue()) {
        val inflate: SettingCellAuthorizationBinding = SettingCellAuthorizationBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return AuthorizationViewHolder(inflate)
        if (viewType == SettingsItem.ItemType.BUTTON.getIntValue()) {
        val inflate2: SettingCellButtonBinding = SettingCellButtonBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        return ButtonViewHolder(inflate2)
        if (viewType == SettingsItem.ItemType.TOGGLE_BUTTON.getIntValue()) {
        val inflate3: SettingCellToggleButtonBinding = SettingCellToggleButtonBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)")
        return ToggleButtonViewHolder(inflate3)
        if (viewType == SettingsItem.ItemType.NOTIFICATION.getIntValue()) {
        val inflate4: SettingCellNotificationBinding = SettingCellNotificationBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate4, "inflate(...)")
        return PushNotificationHolder(inflate4)
        if (viewType == SettingsItem.ItemType.VERSION.getIntValue()) {
        val inflate5: SettingCellVersionBinding = SettingCellVersionBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate5, "inflate(...)")
        return VersionViewHolder(inflate5)
        throw IllegalStateException("viewType " + viewType + " does not satisfy SettingsItem.ItemType enum")
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val settingsItem: SettingsItem = data.get(position)
        if ((holder instanceof AuthorizationViewHolder) && (settingsItem instanceof SettingsItem.Authorization)) {
        ((AuthorizationViewHolder) holder).bind((SettingsItem.Authorization) settingsItem, authorizationButtonIsLoading, AuthorizationListener() {                 override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.AuthorizationListener
        void onSubmit(String email) {
        SettingsViewAdapter.Listener listener
        String str
        listener = SettingsViewAdapter.listener
        str = SettingsViewAdapter.packageName
        listener.onAuthorizeButtonClicked(email, str)
        override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.AuthorizationListener
        void onLogout() {
        SettingsViewAdapter.Listener listener
        listener = SettingsViewAdapter.listener
        listener.onLogoutButtonClicked()
        })
        if ((holder instanceof ButtonViewHolder) && (settingsItem instanceof SettingsItem.Button)) {
        ((ButtonViewHolder) holder).bind((SettingsItem.Button) settingsItem, Function1() {                 override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit onBindViewHolder$lambda$0
        onBindViewHolder$lambda$0 = SettingsViewAdapter.onBindViewHolder$lambda$0(SettingsViewAdapter.this, (SettingsItem.ButtonAction) obj)
        return onBindViewHolder$lambda$0
        })
        if ((holder instanceof ToggleButtonViewHolder) && (settingsItem instanceof SettingsItem.ToggleButton)) {
        ((ToggleButtonViewHolder) holder).bind((SettingsItem.ToggleButton) settingsItem, Function2() {                 override // kotlin.jvm.functions.Function2
        Object invoke(Object obj, Object obj2) {
        Unit onBindViewHolder$lambda$1
        onBindViewHolder$lambda$1 = SettingsViewAdapter.onBindViewHolder$lambda$1(SettingsViewAdapter.this, (SettingsItem.ToggleButtonAction) obj, ((Boolean) obj2).booleanValue())
        return onBindViewHolder$lambda$1
        })
        if ((holder instanceof PushNotificationHolder) && (settingsItem instanceof SettingsItem.PushNotification)) {
        ((PushNotificationHolder) holder).bind((SettingsItem.PushNotification) settingsItem, NotificationListener() {                 override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.NotificationListener
        void onNotificationToggleChanged(boolean value) {
        SettingsViewAdapter.Listener listener
        listener = SettingsViewAdapter.listener
        listener.onNotificationToggleChanged(value)
        override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.NotificationListener
        void onNotificationTimeChanged(DailyNotificationTime time) {
        SettingsViewAdapter.Listener listener
        listener = SettingsViewAdapter.listener
        listener.onNotificationTimeChanged(time)
        })
        if ((holder instanceof VersionViewHolder) && (settingsItem instanceof SettingsItem.Version)) {
        val version: Version = (SettingsItem.Version) settingsItem
        ((VersionViewHolder) holder).bind(version.getVersionCode(), version.getVersionName(), version.getUserID(), Function0() {                 override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit onBindViewHolder$lambda$2
        onBindViewHolder$lambda$2 = SettingsViewAdapter.onBindViewHolder$lambda$2(SettingsViewAdapter.this, settingsItem)
        return onBindViewHolder$lambda$2
        })
    }
    fun VersionViewHolder(binding: SettingCellVersionBinding): public {
        super(binding.getRoot())
        binding = binding
    }
    fun bind(versionCode: Int, versionName: String, userID: String, onClick: Function0<Unit>): Unit {
        itemView.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        Function0.invoke()
        })
        binding.userIDLabel.setText("ID " + userID)
        binding.versionCodeLabel.setText("Version " + versionName + " (" + versionCode + ")")
    }
    fun AuthorizationViewHolder(binding: SettingCellAuthorizationBinding): public {
        super(binding.getRoot())
        binding = binding
        if (itemView.getContext() != null) {
        val button: Button = binding.continueButton
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        button.setBackground(BackgroundFactory.primaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null))
        val editText: EditText = binding.textEdit
        val backgroundFactory2: BackgroundFactory = BackgroundFactory.INSTANCE
        val context2: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)")
        editText.setBackground(BackgroundFactory.textInput$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null))
    }
    fun bind(data: Authorization, isLoading: Boolean, listener: AuthorizationListener): Unit {
        val settingCellAuthorizationBinding: SettingCellAuthorizationBinding = binding
        if (settingCellAuthorizationBinding.textEdit.isFocused()) {
        settingCellAuthorizationBinding.textEdit.clearFocus()
        settingCellAuthorizationBinding.logoutButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        SettingsViewAdapter.AuthorizationListener.onLogout()
        })
        settingCellAuthorizationBinding.authorizedButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        SettingsViewAdapter.AuthorizationViewHolder.bind$lambda$0$1(SettingsViewAdapter.AuthorizationViewHolder.this, settingCellAuthorizationBinding, view)
        })
        settingCellAuthorizationBinding.continueButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        SettingsViewAdapter.AuthorizationViewHolder.onSubmitEmail(listener)
        })
        settingCellAuthorizationBinding.textEdit.setOnEditorActionListener(TextView.OnEditorActionListener() {                 override // android.widget.TextView.OnEditorActionListener
        boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        boolean bind$lambda$0$3
        bind$lambda$0$3 = SettingsViewAdapter.AuthorizationViewHolder.bind$lambda$0$3(SettingsViewAdapter.AuthorizationViewHolder.this, listener, textView, i, keyEvent)
        return bind$lambda$0$3
        })
        if (data.isAuthorized()) {
        val email: String = data.getEmail()
        if (email == null) {
        return
        settingCellAuthorizationBinding.authorizationContainer.setVisibility(8)
        settingCellAuthorizationBinding.authorizedContainer.setVisibility(0)
        settingCellAuthorizationBinding.emailText.setText(email)
        return
        settingCellAuthorizationBinding.authorizationContainer.setVisibility(0)
        settingCellAuthorizationBinding.authorizedContainer.setVisibility(8)
        if (isLoading) {
        if (itemView.getContext() != null) {
        val button: Button = settingCellAuthorizationBinding.continueButton
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        button.setBackground(BackgroundFactory.primaryButtonLoading$default(backgroundFactory, context, 0.0f, 0.0f, 6, null))
        settingCellAuthorizationBinding.progressButton.setVisibility(0)
        settingCellAuthorizationBinding.continueButton.setEnabled(false)
        settingCellAuthorizationBinding.continueButton.setText("")
        return
        if (itemView.getContext() != null) {
        val button2: Button = settingCellAuthorizationBinding.continueButton
        val backgroundFactory2: BackgroundFactory = BackgroundFactory.INSTANCE
        val context2: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)")
        button2.setBackground(BackgroundFactory.primaryButton$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null))
        settingCellAuthorizationBinding.progressButton.setVisibility(8)
        settingCellAuthorizationBinding.continueButton.setEnabled(true)
        settingCellAuthorizationBinding.continueButton.setText(itemView.getResources().getString(R.string.common_continue))
    }
    fun onSubmitEmail(listener: AuthorizationListener): Unit {
        listener.onSubmit(binding.textEdit.getText().toString())
        val itemView: View = itemView
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView")
        ViewExtKt.hideKeyboard(itemView)
    }
    fun ButtonViewHolder(binding: SettingCellButtonBinding): public {
        super(binding.getRoot())
        binding = binding
    }
    fun bind(data: Button, onClick: Function1<ButtonAction, Unit>): Unit {
        binding.buttonLabelWhite.setVisibility(data.getGradient() ? 8 : 0)
        binding.buttonLabelGradient.setVisibility(data.getGradient() ? 0 : 8)
        binding.buttonLabelWhite.setText(data.getTitle())
        binding.buttonLabelGradient.setText(data.getTitle())
        itemView.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        SettingsViewAdapter.ButtonViewHolder.bind$lambda$0(Function1.this, data, view)
        })
    }
    fun ToggleButtonViewHolder(binding: SettingCellToggleButtonBinding): public {
        super(binding.getRoot())
        binding = binding
    }
    fun bind(data: ToggleButton, onToggleButtonChanged: Function2<ToggleButtonAction, Boolean, Unit>): Unit {
        binding.buttonSwitch.setText(data.getTitle())
        binding.buttonSwitch.setChecked(data.isChecked())
        binding.buttonSwitch.setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener() {                 override // android.widget.CompoundButton.OnCheckedChangeListener
        void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        SettingsViewAdapter.ToggleButtonViewHolder.bind$lambda$0(Function2.this, data, compoundButton, z)
        })
    }
    fun PushNotificationHolder(binding: SettingCellNotificationBinding): public {
        super(binding.getRoot())
        binding = binding
        binding.timePicker.setIs24HourView(true)
        setupHoursAndMinutes()
    }
    fun setupHoursAndMinutes(): Unit {
        val findViewById: View = binding.timePicker.findViewById(Resources.getSystem().getIdentifier("hour", "id", "android"))
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)")
        if (findViewById instanceof NumberPicker) {
        val numberPicker: NumberPicker = (NumberPicker) findViewById
        numberPicker.setMinValue(0)
        numberPicker.setMaxValue(23)
        numberPicker.setDisplayedValues((String[]) HOURS.toArray(String[0]))
        val findViewById2: View = binding.timePicker.findViewById(Resources.getSystem().getIdentifier("minute", "id", "android"))
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)")
        if (findViewById2 instanceof NumberPicker) {
        val numberPicker2: NumberPicker = (NumberPicker) findViewById2
        numberPicker2.setMinValue(0)
        numberPicker2.setMaxValue(3)
        numberPicker2.setDisplayedValues((String[]) MINUTES.toArray(String[0]))
    }
    fun bind(data: PushNotification, listener: NotificationListener): Unit {
        String str
        Object obj
        if (data.getTime().hours > 9) {
        str = String.valueOf(data.getTime().hours)
        } else {
        str = AppEventsConstants.EVENT_PARAM_VALUE_NO + data.getTime().hours
        if (data.getTime().minutes > 9) {
        obj = Integer.valueOf(data.getTime().minutes)
        } else {
        obj = AppEventsConstants.EVENT_PARAM_VALUE_NO + data.getTime().minutes
        val str2: String = str + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + obj
        val settingCellNotificationBinding: SettingCellNotificationBinding = binding
        settingCellNotificationBinding.timeLabel.setText(str2)
        settingCellNotificationBinding.timePicker.setHour(data.getTime().hours)
        settingCellNotificationBinding.timePicker.setMinute(data.getTime().minutes / 15)
        settingCellNotificationBinding.timePicker.setOnTimeChangedListener(TimePicker.OnTimeChangedListener() {                 override // android.widget.TimePicker.OnTimeChangedListener
        void onTimeChanged(TimePicker timePicker, int i, int i2) {
        SettingsViewAdapter.PushNotificationHolder.bind$lambda$0$0(SettingCellNotificationBinding.this, listener, timePicker, i, i2)
        })
        settingCellNotificationBinding.notificationSwitch.setChecked(data.isEnabled())
        settingCellNotificationBinding.notificationSwitch.setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener() {                 override // android.widget.CompoundButton.OnCheckedChangeListener
        void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        SettingsViewAdapter.PushNotificationHolder.bind$lambda$0$1(SettingsViewAdapter.NotificationListener.this, this, compoundButton, z)
        })
        settingCellNotificationBinding.pushTimeSetting.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        SettingsViewAdapter.PushNotificationHolder.bind$lambda$0$2(SettingCellNotificationBinding.this, view)
        })
        updatePushTimeSettingVisibility(data.isEnabled())
    }
    private var i3: Int
    private var timePicker: TimePicker
    private var timePicker2: TimePicker
    fun updatePushTimeSettingVisibility(isEnabled: Boolean): Unit {
        if (isEnabled) {
        binding.pushTimeSetting.setVisibility(0)
        } else {
        binding.pushTimeSetting.setVisibility(8)
        binding.timePicker.setVisibility(8)
    }
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
    fun getMINUTES(): List<String> {
        return PushNotificationHolder.MINUTES
    }
    fun getHOURS(): List<String> {
        return PushNotificationHolder.HOURS
    }
}
