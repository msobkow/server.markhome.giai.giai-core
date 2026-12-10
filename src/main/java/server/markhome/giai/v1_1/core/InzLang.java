/*
 *	server.markhome.giai - Guided Intelligence Architecture Implementation v1.1 Core Services - giai-core
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	The core foundation library is Licensed under the GNU Library General Public License, Version 3.0 or later with classpath exception, or under a Commercial
 *	License purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal requirements for your product
 *	and tool development plans, arrange payment using Canadian legal currency transfer facilities, and receive your customized Commercial License granting permission
 *	to privately and commercially extend and enhance the GNU Library GPL 3.0 or later licensed code base that comprises giai-core.
 *
 *	GiAI is an "ethical" projects because all of the source code requires that users, developers, integrators, or distributors of any
 *	kind rely on from this code base must comply with International Human Rights Treaties as signed on to by Canada and interpreted
 *	by our Supreme Court of Canada, usually through Canadian Charter of Rights cases. The Canadian Charter of Rights isn't a perfect
 *	document, but in combination with our Treaty Agreements and Supreme Court interpretations, it provides solid guarantees of mutual
 *	respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make political
 *	and religious choices as you see fit, and to expect to be treated with a modicum of courtesy in public. These rights don't just apply
 *	to Canadian Citizens, but to anybody who is in Canada that is a Human Being regardless of race, creed, sex, or sexual orientation.
 *
 *	Our Human Rights are a key aspect of what it means to be Canadian.
 *
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your organization is rebranded, merged, or restructured, or if
 *	you violate International or Canadian Legal Restrictions on Software Development and Deployment.
 *
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *
 *	Samples of the Commercial License permission grants are available at the following URLs.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/sample-giai-v1_1-ethical-development-license.txt
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/sample-giai-v1_1-ethical-deployment-license.txt
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/sample-giai-v1_1-ethical-distribution-license.txt
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/sample-giai-v1_1-transferrable-ethical-license.txt
 *
 *	The samples do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *
 *	You may obtain a copy of the GNU Library General Public License at:
 *
 *		http://gnu.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, and Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: LGPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.core;

import org.teavm.jso.JSExport;
import org.teavm.jso.JSObject;
import org.teavm.jso.JSProperty;

import java.time.*;

import java.util.*;


import java.util.Properties;

/**
 * InzLang is a language property loader/container for the translations associated with a given language code.
 * There are 3 properties required for each .properties file associated with an InzLang instance: _InzLangCode (primary key),
 * _InzEnglishName, and _InzNlsName (the NLS name for the language in the regional dialect of the language.)
 * 
 * _InzLangCode is either a 2-letter ISO-639 code, or a 5-character value consisting of a 2-letter ISO-639 code followed by "-"
 * and a ISO 3166-1 alpha-2 code for the country/region of specialization. Thus "fr-ca" falls back to "fr" and then "en" for probing.
 * 
 * The translations attribute is the loaded .properties for the language translations themselves.  InzLang is a reference to the
 * cached, loaded InzLang instance for the fallback language.
 * 
 * InzLang implements Comparable<InzLang> so that it can be sorted in a list of languages by langCode.
 * 
 * InzLang also implements equals() and hashCode() based on the langCode, so that it can be used in collections like HashMap.
 * 
 * The x(String key) method is used to retrieve a translation for a given key, falling back to null if the key is not found.
 * 
 * The addTranslation(String key, String value) method allows adding translations dynamically to the InzLang instance.
 * 
 * The toString() method provides a string representation of the InzLang instance, not including the properties themselves, as
 * they will often number in the hundreds or thousands.
 * 
 * NOTE: GPT-4.1 seems to be auto-completing a lot of code as I edit with VSCode, so some credit to the tool for this implementation
 * is due. It seems to be learning the intent and purpose of the code as I write it, so there is more contextual awareness to
 * GPT-4.1 than previous releases of any LLM's I've tried to date of any size. I presume, however, that Microsoft's Copilot
 * is running a "full-fat" customized LLM that would require me to buy thousands of dollars worth of hardware to use locally.
 * 
 * One place where GPT-4.1 really shines is documenting the code I wrote.  It has a much better understanding of intent than
 * prior versions.
 * 
 * @author Mark Stephen Sobkow
 */
public class InzLang implements IInzLang {
    public final static String LANG_CODE_PROP = "_InzLangCode";
    public final static String ENGLISH_NAME_PROP = "_InzEnglishName";
    public final static String NLS_NAME_PROP = "_InzNlsName";
    protected String langCode = null;
    protected String englishName = null;
    protected String nlsName = null;

    protected String iso639 = null;
    protected String iso3166 = null;
    protected Properties translations = null;

    public InzLang() {};

    /**
     * Construct and InzLang specifying the langCode, englishName, and nlsName, in that order.
     * 
     * @param langCode
     * @param englishName
     * @param nlsName
     */
    public InzLang(String langCode, String englishName, String nlsName) {
        setLangCode(langCode);
        setEnglishName(englishName);
        setNlsName(nlsName);
    }

    /**
     * Returns the language code for this InzLang instance.
     * The langCode is either a 2-letter ISO-639 code or a 5-character code consisting of a 2-letter ISO-639 code
     * followed by a hyphen and a 2-letter ISO 3166-1 alpha-2 code.
     *
     * @see #setLangCode(String)
     * @see #getIso639()
     * @see #getIso3166()
     * 
     * @throws InvalidArgumentException if langCode is null, empty, or blank, or if it is not 2 or 5 characters long,
     *         or if a 5-character langCode does not have a hyphen separating the codes.
     * @return the language code as a String, always in lowercase.
     */
    public final String getLangCode() {
        return langCode;
    }

    /**
     * Sets the language code for this InzLang instance.
     * The langCode must be either a 2-letter ISO-639 code or a 5-character code consisting of a 2-letter ISO-639 code
     * followed by a hyphen and a 2-letter ISO 3166-1 alpha-2 code.
     * If the langCode is 2 characters, it defaults the fallbackLangCode to "en" if not already set.
     * If the langCode is 5 characters, it sets the iso639 and iso3166 properties accordingly.
     *
     * @see #getLangCode()
     * @see #getIso639()
     * @see #getIso3166()
     *
     * @throws InvalidArgumentException if langCode is null, empty, or blank, or if it is not 2 or 5 characters long,
     *         or if a 5-character langCode does not have a hyphen separating the codes.
     * @param langCode
     */
    public final void setLangCode(String langCode) {
        if (langCode == null || langCode.isEmpty() || langCode.isBlank()) {
            throw IGiAIInvalidArgumentException.getService().newInstance("langCode is required");
        }
        if (langCode.length() == 2) {
            this.langCode = langCode.toLowerCase();
            this.iso639 = langCode;
            this.iso3166 = null;
        }
        else if (langCode.length() == 5) {
            if(langCode.charAt(2) != '-') {
                throw IGiAIInvalidArgumentException.getService().newInstance("5-character langCode must be separated by a hyphen in between the pair of 2-letter codes");
            }
            this.langCode = langCode.toLowerCase();
            this.iso639 = langCode.substring(0, 1);
            this.iso3166 = langCode.substring(3, 4);
        }
        else {
            throw IGiAIInvalidArgumentException.getService().newInstance("langCode must be either 2 or 5 characters");
        }
    }

    /**
     * Returns the English name of the language.
     * This is the name of the language in English, which is used for display purposes.
     *
     * @see #setEnglishName(String)
     * @return the English name of the language as a String.
     * 
     * @throws InvalidArgumentException if englishName is null, empty, or blank.
     */
    public final String getEnglishName() {
        return englishName;
    }

    /**
     * Sets the English name of the language.
     * This is the name of the language in English, which is used for display purposes.
     *
     * @see #getEnglishName()
     *
     * @throws InvalidArgumentException if englishName is null, empty, or blank.
     * @param englishName the English name of the language as a String.
     */
    public final void setEnglishName(String englishName) {
        if (englishName == null || englishName.isEmpty() || englishName.isBlank()) {
            throw IGiAIInvalidArgumentException.getService().newInstance("englishName is required");
        }
        this.englishName = englishName;
    }

    /**
     * Returns the NLS name of the language.
     * This is the name of the language in its native script or regional dialect, used for display purposes.
     *
     * @see #setNlsName(String)
     * @return the NLS name of the language as a String.
     * 
     * @throws InvalidArgumentException if nlsName is null, empty, or blank.
     */
    public final String getNlsName() {
        return nlsName;
    }

    /**
     * Sets the NLS name of the language.
     * This is the name of the language in its native script or regional dialect, used for display
     * purposes.
     *
     * @see #getNlsName()
     *
     * @throws InvalidArgumentException if nlsName is null, empty, or blank.
     * @param nlsName the NLS name of the language as a String.
     */
    public final void setNlsName(String nlsName) {
        if (nlsName == null || nlsName.isEmpty() || nlsName.isBlank()) {
            throw IGiAIInvalidArgumentException.getService().newInstance("nlsName is required");
        }
        this.nlsName = nlsName;
    }

    /**
     * Returns the ISO 639 code for this InzLang instance.
     * This is the 2-letter ISO-639 code that represents the language.
     *
     * @see #setLangCode(String)
     * @return the ISO 639 code as a String.
     */
    public final String getIso639() {
        return iso639;
    }

    /**
     * Returns the ISO 3166 code for this InzLang instance.
     * This is the 2-letter ISO 3166-1 alpha-2 code that represents the country or region of specialization.
     *
     * @see #setLangCode(String)
     * @return the ISO 3166 code as a String, or null if not applicable.
     */
    public final String getIso3166() {
        return iso3166;
    }

    /**
     * Sets the translations for this InzLang instance.
     * The translations are loaded from a .properties file and stored in a Properties object.
     * This method is typically called after loading the translations from a file.
     *
     * @see #getTranslations()
     *
     * @throws InvalidArgumentException if translations is null.
     * @param translations the Properties object containing the translations for this language.
     */
    protected void setTranslations(Properties translations) {
        if (translations == null) {
            throw IGiAIInvalidArgumentException.getService().newInstance("translations cannot be null");
        }
        this.translations = translations;
    }

    /**
     * Returns the translations for this InzLang instance.
     * The translations are stored in a Properties object and can be used to retrieve translation values by key.
     *
     * @see #setTranslations(Properties)
     * @return the Properties object containing the translations for this language.
     */
    protected final Properties getTranslations() {
        return translations;
    }

    /**
     * Retrieves a translation for a given key from the translations of this InzLang instance.
     * If the key is not found in the current language's translations, it falls back to the fallback language's translations.
     *
     * @param key the key for which to retrieve the translation.
     * @return the translation value as a String, or null if the key is not found in either language's translations.
     * 
     * @throws InvalidStateException if translations have not been loaded for this language.
     */
    public String x(String key) {
        if (translations == null) {
            throw IGiAIInvalidStateException.getService().newInstance("Translations not loaded for language: " + langCode);
        }
        String value = translations.getProperty(key);
        return value;
    }

    /**
     * Adds a translation for a given key to the translations of this InzLang instance.
     * If the translations Properties object is null, it initializes it.
     * If the key is null, empty, or blank, it throws an InvalidArgumentException.
     * If the value is null, it throws an InvalidArgumentException.
     *
     * @param key the key for the translation.
     * @param value the translation value to be added.
     * 
     * @throws InvalidArgumentException if key is null, empty, or blank, or if value is null.
     */
    public void addTranslation(String key, String value) {
        if (translations == null) {
            translations = new Properties();
        }
        if (key == null || key.isEmpty() || key.isBlank()) {
            throw IGiAIInvalidArgumentException.getService().newInstance("Translation key cannot be null or empty");
        }
        if (value == null) {
            throw IGiAIInvalidArgumentException.getService().newInstance("Translation value cannot be null");
        }
        translations.setProperty(key, value);
    }

    /**
     * Check if this instance contains the specified key.
     * This method checks if the translations Properties object contains the specified key.
     * If the translations are null, it returns false.
     */
    public boolean containsKey(String key) {
        if (translations == null) {
            return false; // No translations loaded, so no keys can be present
        }
        return translations.containsKey(key);
    }

    /**
     *  Compares this InzLang instance with another InzLang instance based on the langCode.
     *  If the other instance is null, this instance is considered greater.
     *  The comparison is done lexicographically based on the langCode.
     *
     *  @param other the InzLang instance to compare with.
     *  @return a negative integer, zero, or a positive integer as this instance's langCode is less than,
     *          equal to, or greater than the specified instance's langCode.
     */
    @Override
    public int compareTo(InzLang other) {
        if (other == null) {
            return 1; // This instance is greater than null
        }
        return this.langCode.compareTo(other.langCode);
    }

    /**
     * Checks if this InzLang instance is equal to another object.
     * Two InzLang instances are considered equal if their langCode values are the same.
     * @param obj the object to compare with.
     * @return true if the other object is an InzLang instance with the same langCode, false otherwise.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof InzLang)) return false;
        InzLang other = (InzLang) obj;
        return langCode.equals(other.langCode);
    }
    
    /**
     * Returns the hash code for this InzLang instance.
     * The hash code is based on the langCode, which is used for equality checks in collections like HashMap.
     *
     * @return the hash code as an int.
     */
    @Override
    public int hashCode() {
        return langCode.hashCode();
    }

    /**
     * Returns a string representation of this InzLang instance.
     * The string includes the langCode, englishName, nlsName, fallbackLangCode, iso639, and iso3166.
     * It does not include the translations properties themselves, as they can be numerous.
     *
     * @return a string representation of this InzLang instance.
     */
    @Override
    public String toString() {
        return "InzLang{" +
                "langCode='" + langCode + '\'' +
                ", englishName='" + englishName + '\'' +
                ", nlsName='" + nlsName + '\'' +
                ", iso639='" + iso639 + '\'' +
                ", iso3166='" + iso3166 + '\'' +
                '}';
    }

    /**
     * Load the attributes of this InzLang instance from the given Properties object.
     * This method is typically used to initialize the InzLang instance with translations loaded from a .properties file.
     * It sets the langCode, englishName, nlsName, and fallbackLangCode based on the properties provided.
     * @see #setLangCode(String)
     * @see #setEnglishName(String)
     * @see #setNlsName(String)
     * @see #setFallbackLangCode(String)
     * @throws InvalidArgumentException if the required properties are not present in the Properties object.
     * @param properties the Properties object containing the language attributes.
     */
    public void loadFromProperties(Properties properties) {
        if (properties == null) {
            throw IGiAIInvalidArgumentException.getService().newInstance("Properties cannot be null");
        }
        String langCode = properties.getProperty(LANG_CODE_PROP);
        if (langCode == null || langCode.isEmpty() || langCode.isBlank()) {
            throw IGiAIInvalidArgumentException.getService().newInstance("Language code (_InzLangCode) is required");
        }
        setLangCode(langCode);
        
        String englishName = properties.getProperty(ENGLISH_NAME_PROP);
        if (englishName == null || englishName.isEmpty() || englishName.isBlank()) {
            throw IGiAIInvalidArgumentException.getService().newInstance("English name (_InzEnglishName) is required");
        }
        setEnglishName(englishName);
        
        String nlsName = properties.getProperty(NLS_NAME_PROP);
        if (nlsName == null || nlsName.isEmpty() || nlsName.isBlank()) {
            throw IGiAIInvalidArgumentException.getService().newInstance("NLS name (_InzNlsName) is required");
        }
        setNlsName(nlsName);
        
        Properties translations = new Properties();
        for (String key : properties.stringPropertyNames()) {
            translations.setProperty(key, properties.getProperty(key));
        }
        setTranslations(translations);
    }

    /**
     * Apply the InzLang instance to the given Properties object.
     * This method is typically used to apply the translations to a Properties object for use in the application.
     * It does not modify the InzLang instance itself, but rather applies its translations to the provided Properties object.
     *
     * @param properties the Properties object to which the translations will be applied.
     */
    public void applyToProperties(Properties properties) {
        if (translations != null) {
            for (String key : translations.stringPropertyNames()) {
                properties.setProperty(key, translations.getProperty(key));
            }
        }
        // Note: This method does not apply the fallbackLang translations, as it is assumed that
        // the caller will handle that if needed. The InzLang instance itself remains unchanged.
    }

    /**
     * Initialize the translations member of this instance as a new Properties object.
     * This method is typically called when the translations are not yet loaded, and it prepares the instance
     * to hold translations that can be added later. The required properties _InzLangCode, _InzEnglishName,
     * _InzNlsName, and optionally _InzFallbackLangCode are set in the newly created translations Properties object,
     * which overwrites any existing translations.
     * 
     * Do NOT invoke this method if you already have translations in the instance, as it will remove them.
     *
     * @see #addTranslation(String, String)
     */
    public void initTranslations() {
        if (translations == null) {
            translations = new Properties();
        }
        translations.setProperty(LANG_CODE_PROP, langCode);
        translations.setProperty(ENGLISH_NAME_PROP, englishName);
        translations.setProperty(NLS_NAME_PROP, nlsName);
    }
}
