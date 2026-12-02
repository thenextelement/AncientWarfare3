package xyz.dylanlogan.ancientwarfare.core.util;

import java.awt.image.BufferedImage;

import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;

/**
 * Not a SimpleTexture on purpose: MCPatcher (bundled in Angelica) unloads every SimpleTexture that has
 * no backing resource file on each resource reload, which turned these textures into the missing texture.
 */
public class TextureImageBased extends AbstractTexture {

    BufferedImage image;

    public TextureImageBased(ResourceLocation par1ResourceLocation, BufferedImage image) {
        this.image = image;
    }

    @Override
    public void loadTexture(IResourceManager par1ResourceManager) {
        TextureUtil.uploadTextureImage(getGlTextureId(), image);
    }

    public void reUploadImage() {
        TextureUtil.uploadTextureImage(getGlTextureId(), image);
    }

}
