/*
 * SPDX-License-Identifier: Apache-2.0
 */

package com.google.android.settings.spa

import android.content.Context
import com.android.settings.spa.SettingsSpaEnvironment
import com.google.android.settings.update.SoftwareUpdatePageProvider

class SettingsGoogleSpaEnvironment(context: Context) : SettingsSpaEnvironment(context) {

    override fun settingsPageProviders() =
        super.settingsPageProviders() + SoftwareUpdatePageProvider
}
