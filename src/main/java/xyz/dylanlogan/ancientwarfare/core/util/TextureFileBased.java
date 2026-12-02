package xyz.dylanlogan.ancientwarfare.core.util;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;

/**
 * Not a SimpleTexture on purpose: MCPatcher (bundled in Angelica) unloads every SimpleTexture that has
 * no backing resource file on each resource reload, which turned these textures into the missing texture.
 */
public class TextureFileBased extends AbstractTexture {

    private File file;

    public TextureFileBased(ResourceLocation par1ResourceLocation, File file) {
        this.file = file;
    }

    @Override
    public void loadTexture(IResourceManager par1ResourceManager) {
        BufferedImage image;
        try {
            image = ImageIO.read(file);
            TextureUtil.uploadTextureImage(getGlTextureId(), image);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
