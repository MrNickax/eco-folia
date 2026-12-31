package com.willfp.eco.internal.spigot.proxy.v1_21_8.packet

import com.willfp.eco.core.display.Display
import com.willfp.eco.core.packet.PacketEvent
import com.willfp.eco.core.packet.PacketListener
import com.willfp.eco.internal.spigot.proxy.common.asBukkitStack
import com.willfp.eco.internal.spigot.proxy.common.packet.display.frame.DisplayFrame
import com.willfp.eco.internal.spigot.proxy.common.packet.display.frame.lastDisplayFrame
import net.minecraft.network.protocol.game.ClientboundSetPlayerInventoryPacket

/**
 * Displays the items sent one slot at a time by inventory index.
 *
 * The server sends this instead of a container slot whenever a plugin sets a slot of a player's
 * inventory, or an item is put back in it, so without this those items showed undisplayed until
 * the next full resend. Both senders give the packet its own copy of the item, so displaying it in
 * place never touches the real one.
 */
object PacketSetPlayerInventory : PacketListener {
    override fun onSend(event: PacketEvent) {
        val packet = event.packet.handle as? ClientboundSetPlayerInventoryPacket ?: return

        Display.display(packet.contents.asBukkitStack(), event.player)

        event.player.lastDisplayFrame = DisplayFrame.EMPTY
    }
}
