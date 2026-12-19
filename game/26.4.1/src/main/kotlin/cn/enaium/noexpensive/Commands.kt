/*
 * Copyright (c) 2026 Enaium
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package cn.enaium.noexpensive

import cn.enaium.noexpensive.config.NoExpensiveConfig
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents
import net.minecraft.core.registries.Registries
import kotlin.jvm.optionals.getOrNull

/**
 * @author Enaium
 */
object Commands {
    @JvmStatic
    fun initializer() {
        // The build context of the command registration does not contain the registries anymore, so they are
        // read from the server when it is started.
        ServerLifecycleEvents.SERVER_STARTED.register { server ->
            val map = server.registryAccess().lookup(Registries.ENCHANTMENT)
                .map { registry -> registry.keySet().map { it.toString() } }
                .getOrNull()?.toList() ?: emptyList()
            NoExpensiveConfig.compatibility =
                NoExpensiveConfig.compatibility.copy(keyOptions = map, valueOptions = map)
        }
    }
}
