package com.example.datapipilineservice.scrapper;

import com.microsoft.playwright.*;
import java.util.*;

public class RealEstateScraper {

    public List<Map<String, String>> scrape() {
        List<Map<String, String>> listings = new ArrayList<>();

        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium()
                    .launch(new BrowserType.LaunchOptions().setHeadless(true));
            Page page = browser.newPage();

            page.navigate("https://www.stanoviskopje.mk/stanovi");
            page.waitForSelector("ul.info.clearfix.with-names");

            // Grab all listing elements
            List<ElementHandle> listingULs = page.querySelectorAll("ul.info.clearfix.with-names");

            for (ElementHandle ul : listingULs) {
                Map<String, String> listing = new HashMap<>();

                // 1️⃣ Title & href
                ElementHandle linkElem = ul.querySelector("li.title h2 a.link-large");
                if (linkElem != null) {
                    String href = linkElem.getAttribute("href").trim();
                    // make href absolute if relative
                    if (!href.startsWith("http")) {
                        href = "https://www.stanoviskopje.mk" + href;
                    }
                    listing.put("title", linkElem.getAttribute("title").trim());
                    listing.put("href", href);
                }

                // 2️⃣ Services (price, area, rooms)
                ElementHandle servicesElem = ul.querySelector("li.services");
                if (servicesElem != null) {
                    for (ElementHandle span : servicesElem.querySelectorAll("span")) {
                        String titleAttr = span.getAttribute("title");
                        String text = span.innerText().trim();
                        if ("Квадратура".equals(titleAttr)) {
                            if (text.contains("m")) listing.put("area", text);
                            else listing.put("price", text);
                        } else if ("Соби".equals(titleAttr)) {
                            listing.put("rooms", text);
                        } else if (!listing.containsKey("price")) {
                            listing.put("price", text);
                        }
                    }
                }

                // 3️⃣ Fields on listing page
                ElementHandle fieldsElem = ul.querySelector("li.fields");
                if (fieldsElem != null) {
                    for (ElementHandle cell : fieldsElem.querySelectorAll("div.table-cell")) {
                        ElementHandle nameElem = cell.querySelector("div.name");
                        ElementHandle valueElem = cell.querySelector("div.value");
                        if (nameElem != null && valueElem != null) {
                            String name = nameElem.innerText().trim();
                            String value = valueElem.innerText().trim();
                            if (!name.isEmpty() && !value.isEmpty()) listing.put(name, value);
                        }
                    }
                }

                // 4️⃣ Date
                ElementHandle dateElem = ul.querySelector("li.system span.date");
                if (dateElem != null) listing.put("date", dateElem.innerText().trim());

                // 5️⃣ Scrape detail page in a new tab
                String href = listing.get("href");
                if (href != null && !href.isEmpty()) {
                    Page detailPage = browser.newPage(); // open new tab
                    Map<String, String> details = scrapeDetails(detailPage, href);
                    detailPage.close();
                    listing.putAll(details);
                }

                listings.add(listing);
            }

            browser.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return listings;
    }

    // Scrape detail page using a given Page instance
    public Map<String, String> scrapeDetails(Page page, String url) {
        Map<String, String> details = new HashMap<>();
        try {
            page.navigate(url);
            page.waitForSelector("div.body div.table-cell.clearfix");

            for (ElementHandle field : page.querySelectorAll("div.body div.table-cell.clearfix")) {
                ElementHandle nameElem = field.querySelector("div.name span");
                ElementHandle valueElem = field.querySelector("div.value");

                if (nameElem != null && valueElem != null) {
                    String name = nameElem.innerText().trim();
                    String value = valueElem.innerText().trim();
                    if (!name.isEmpty() && !value.isEmpty()) {
                        details.put(name, value);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error scraping details for: " + url);
            e.printStackTrace();
        }
        return details;
    }
}
