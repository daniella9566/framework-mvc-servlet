package mg.itu.upload;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Classe MapFile pour gérer les fichiers uploadés
 * Contient: filename, extension, tableau de bytes
 */
public class MapFile {

    private String filename;
    private String extension;
    private byte[] bytes;

    public MapFile() {}

    public MapFile(String filename, String extension, byte[] bytes) {
        this.filename = filename;
        this.extension = extension;
        this.bytes = bytes;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public String getExtension() {
        return extension;
    }

    public void setExtension(String extension) {
        this.extension = extension;
    }

    public byte[] getBytes() {
        return bytes;
    }

    public void setBytes(byte[] bytes) {
        this.bytes = bytes;
    }

    public long getSize() {
        return bytes != null ? bytes.length : 0;
    }

    /**
     * Extrait l'extension du filename
     */
    public static String extractExtension(String filename) {
        if (filename == null || filename.isEmpty()) {
            return "";
        }
        int lastDot = filename.lastIndexOf('.');
        if (lastDot == -1 || lastDot == filename.length() - 1) {
            return "";
        }
        return filename.substring(lastDot + 1);
    }

    /**
     * Extrait le nom sans extension
     */
    public static String extractNameWithoutExtension(String filename) {
        if (filename == null || filename.isEmpty()) {
            return "";
        }
        int lastDot = filename.lastIndexOf('.');
        if (lastDot == -1) {
            return filename;
        }
        return filename.substring(0, lastDot);
    }

    /**
     * Enregistre le fichier dans le dossier donné
     * Retourne le chemin complet du fichier écrit
     */
    public String saveTo(String dossier) throws IOException {
        Path dir = Paths.get(dossier);
        Files.createDirectories(dir);

        // Sécurité : on ne garde que le nom, jamais un chemin (ex: ../../etc/passwd)
        String nomPropre = Paths.get(filename.replace("\\", "/")).getFileName().toString();

        Path cible = dir.resolve(nomPropre);
        Files.write(cible, bytes);
        return cible.toString();
    }
}
