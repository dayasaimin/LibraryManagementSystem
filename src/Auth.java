import java.util.*;
import java.nio.file.*;
import java.security.*;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
final class Auth {
 static final Path FILE=Paths.get("credentials.properties");
 static String hash(String password, byte[] salt) throws Exception { return Base64.getEncoder().encodeToString(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(new PBEKeySpec(password.toCharArray(),salt,120000,256)).getEncoded()); }
 static Properties load() throws Exception { Properties p=new Properties(); if(Files.exists(FILE)) try(var in=Files.newInputStream(FILE)){p.load(in);} return p; }
 static Person login(int id,String password,ArrayList<Person> users) { try { String v=load().getProperty(""+id); if(v==null)return null; String[] parts=v.split(":"); if(!MessageDigest.isEqual(hash(password,Base64.getDecoder().decode(parts[0])).getBytes(java.nio.charset.StandardCharsets.UTF_8),parts[1].getBytes(java.nio.charset.StandardCharsets.UTF_8)))return null; for(Person u:users) if(u.getID()==id && (u instanceof Admin || u instanceof Librarian || u instanceof Clerk || u instanceof Borrower))return u; } catch(Exception e){System.out.println("Credential read failed");} return null; }
 static void enroll(Person user) { System.out.print("Set password (at least 8 characters): "); String pass=ConsoleInput.password(); while(pass.length()<8){System.out.print("Try again: ");pass=ConsoleInput.password();} try { Properties p=load(); byte[] salt=new byte[16];new SecureRandom().nextBytes(salt);p.setProperty(""+user.getID(),Base64.getEncoder().encodeToString(salt)+":"+hash(pass,salt));try(var out=Files.newOutputStream(FILE)){p.store(out,"Local demo credentials");} }catch(Exception e){throw new IllegalArgumentException("Cannot save credentials",e);} }
}
