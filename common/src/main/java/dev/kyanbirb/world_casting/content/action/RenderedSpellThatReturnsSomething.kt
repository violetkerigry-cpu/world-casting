package dev.kyanbirb.world_casting.content.action

import at.petrak.hexcasting.api.casting.RenderedSpell
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.eval.vm.CastingImage
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.utils.TreeList

interface RenderedSpellThatReturnsSomething : RenderedSpell {
    override fun cast(
        env: CastingEnvironment,
        image: CastingImage
    ): CastingImage? {
        super.cast(env, image)

        return image.copy(
            stack = TreeList.from(image.stack + getReturnValue(env, image)),
            parenCount = image.parenCount,
            parenthesized = image.parenthesized,
            escapeNext = image.escapeNext,
            opsConsumed = image.opsConsumed
        )
    }

    fun getReturnValue(env: CastingEnvironment, image: CastingImage): List<Iota>
}