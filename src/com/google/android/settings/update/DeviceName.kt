/*
 * SPDX-FileCopyrightText: Evolution X
 * SPDX-License-Identifier: Apache-2.0
 */

package com.google.android.settings.update

import android.os.Build
import android.os.SystemProperties

/** The name the device is sold under, or its model. */
internal val deviceName: String
    get() = SystemProperties.get("ro.product.marketname", Build.MODEL)
