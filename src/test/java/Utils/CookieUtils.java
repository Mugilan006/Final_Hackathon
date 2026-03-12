package Utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;

public class CookieUtils {

    private static final String COOKIE_FILE = "cookies.data";

    // Save cookies after manual login
    public static void saveCookies(WebDriver driver) {

        try {

            FileWriter writer = new FileWriter(COOKIE_FILE);

            Set<Cookie> cookies = driver.manage().getCookies();

            for (Cookie cookie : cookies) {

                writer.write(
                        cookie.getName() + ";" +
                        cookie.getValue() + ";" +
                        cookie.getDomain() + ";" +
                        cookie.getPath() + ";" +
                        cookie.isSecure() + "\n"
                );
            }

            writer.close();

            System.out.println("Cookies saved successfully.");

        } catch (Exception e) {

            System.out.println("Error saving cookies: " + e.getMessage());
        }
    }

    // Load saved cookies
    public static void loadCookies(WebDriver driver) {

        try {

            File file = new File(COOKIE_FILE);

            if (!file.exists()) {

                System.out.println("No cookie file found.");
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(";");

                Cookie cookie = new Cookie.Builder(data[0], data[1])
                        .domain(data[2])
                        .path(data[3])
                        .isSecure(Boolean.parseBoolean(data[4]))
                        .build();

                driver.manage().addCookie(cookie);
            }

            reader.close();

            System.out.println("Cookies loaded successfully.");

        } catch (Exception e) {

            System.out.println("Error loading cookies: " + e.getMessage());
        }
    }
}