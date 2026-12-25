package com.modable.modfixes.mixin;

import com.modable.modfixes.Rules;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ForgingScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.SmithingScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ForgingScreenHandler.class)
public abstract class ForgingMixin {
   @Inject(method = "canTakeOutput", at = @At("HEAD"), cancellable = true)
   private void modfixes$lock(PlayerEntity player, boolean present, CallbackInfoReturnable<Boolean> cir) {
      if (!((Object) this instanceof SmithingScreenHandler)) return;
      ScreenHandler self = (ScreenHandler) (Object) this;
      ItemStack result = self.getSlot(3).getStack();
      if (player instanceof ServerPlayerEntity && Rules.isUpgrade(self, result) && !Rules.canSmith(player, result)) {
         cir.setReturnValue(false);
      }
   }
}
