package cn.enaium.noexpensive.config

import cn.enaium.mineconf.core.MineConf
import cn.enaium.mineconf.core.MineConfService
import cn.enaium.mineconf.core.gui.render.IdExtension
import cn.enaium.mineconf.core.gui.render.ScreenExtension
import cn.enaium.mineconf.core.gui.render.nameRender

/**
 * @author Enaium
 */
class MineConfServiceImpl : MineConfService {
    override fun conf(): MineConf {
        return MineConf("noexpensive", "NoExpensive", NoExpensiveConfig)
    }

    /**
     * The compatibility holds enchantment ids, which the game has no icon for, so they are listed with
     * the name the game gives them. The search finds an enchantment by that name or by the id.
     */
    override fun extensions(): Collection<ScreenExtension> {
        return listOf(IdExtension(listOf("compatibility"), nameRender()))
    }
}