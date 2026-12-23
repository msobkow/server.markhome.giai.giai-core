/*
 *	server.markhome.giai.v1_1.core - Guided Intelligence Architecture Implementation v1.1 Core Services
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 giai-core components are Licensed under the GiAI Ethical Library General Public License, Version 1.1 or later, or under a GiAI Ethical Commercial License,
 *	Version 1.1 or later (see samples for details about what capabilties each Commercial License grants.) To purchase GiAI 1.1 Ethical Commercial Licenses, contact Mark Stephen
 *	Sobkow at mail:mark.sobkow@gmail.com and negotiate terms to cover your legal requirements for your product and tool development plans, arrange payment using Canadian legal
 *	currency transfer facilities, and receive your customized Commercial License granting permission to extend, enhance, and possibly modify the licensed code.  The specific
 *	terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 giai-core is an "ethical" project because all of the source code requires that users, developers, integrators, or distributors of any kind rely on code from this code base must
 *	comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme Court of Canada, usually through Canadian Charter of Rights cases.
 *	The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court interpretations, it provides solid guarantees of
 *	mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make political and religious choices as you
 *	see fit, and to expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens, but to anybody who is in Canada that is a
 *	Human Being regardless of race, creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings is that the GiAI Ethical license
 *	DO NOT recognize the use of the "Notwithstanding Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian Charter of Rights. Human Rights
 *	are endemic to being a human being and may NOT be overridden nor taken away at the stroke of a pen by any level of government in Canada or elsewhere.
 *
 *	No exceptions.
 *
 *	Our Human Rights are a key aspect of what it means to be Canadian.
 *
 *	Because the key technologies of GiAI are licensed under Ethical GPL and Ethical LGPL terms, only civilized nations that respect human rights as described by the Canadian
 *	Charter of Rights and interpreted by the Canadian Supreme Court are allowed access to the GiAI technology. If your nation is guilty of war crimes, genocide, invading other
 *	nations, assaulting other nations physically, psychologically, or financially, or any other similar violation of the fundamental human right to life and the pursuit of a
 *	happy, secure, safe environment to enjoy it in, you are denied access until such time as you can demonstrate consistently civilized behaviour and that the systemic Human
 *	Rights Issues with your Nation, State, Territory, Province, District, or Region have been addressed and will not recur. Until such time as the issues have been addressed,
 *	no business, organization, group, department, government, agency, or other legal entity within the boundaries of the affected legal domain has the authority to leverage
 *	or even possess GiAI technology.
 *
 *
 *	COMMERCIAL LICENSE OPTIONS
 *
 *	In the event that you purchase an Ethical Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate International
 *	or Canadian Legal Restrictions on Software Development and Deployment, or if your nation, state, province, or territory violates human rights as described above. An
 *	Ethical Development License grants the right to leverage the GiAI technology on internal projects, usually with internal modifications and changes made to suit the
 *	business environment of the client, but not to deploy or expose the software so implemented for use by external agents of any capacity to the organization. Only
 *	direct employees of the organization may even use the resulting software.
 *
 *	In the event that you purchase an Ethical Commercial Deployment License, you are granted the rights of an Ethical Commercial Development License, and additionally granted
 *	the right to distribute unmodified GiAI code that your application needs so that the general public can access and use your application and code base, including any
 *	organizational or business partners that you may have.
 *
 *	In the event that you purchase an Ethical Commercial Distribution License, you are granted the rights of an Ethical Commercial Deployment License, and additionally
 *	granted the right to distribute GiAI code that has been customized and modified for your application needs so that the general public can access and use your application
 *	and code base.
 *
 *	In the event that you purchase an Ethical Transferrable Commercial License, you are granted the rights of an Ethical Commercial Distribution License, and additionally
 *	granted the rights to transfer your to transfer your Ethical Commercial Distribution License and Code Based to another entity of the same or smaller scope and scale of
 *	service provisioning, divesting yourself of the asset (presumably at a profit to the organization.) If the transferee serves a larger community or is a larger organization,
 *	the terms of the license have to be renegotiated and adjusted accordingly.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the License or
 *	Commercial License applicable to the source code files in question.
 *
 *	The GiAI Ethical Library General Public License, Version 1.1, the GiAI Ethical General Public License, Version 1.1, and the Samples of the GiAI Commercial License permission
 *	grants, Version 1.1 are available at the following URL.  You should also have received samples of the various GiAI licenses with this module of application code or
 *	driver data as applicable to the module and/or sub-elements of the module.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-Library-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Development-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Deployment-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Distribution-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Transferrable-Ethical-Commercial-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-GPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-LGPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/APACHE-2.0-License.txt
 *
 *	You may obtain copies of the General Public License and Library General Public License at the following URL if copies have not been included with this source code module:
 *
 *	    http://gnu.org/
 *
 *	You may obtain copies of the Apache License URL if copies have not been included with this source code module:
 *
 *	    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mail:mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-Library-General-Public-License
 */

package server.markhome.giai.v1_1.core;

import org.teavm.jso.JSExport;
import org.teavm.jso.JSObject;
import org.teavm.jso.JSProperty;

import java.time.*;

import java.util.*;

import java.util.concurrent.atomic.AtomicReference;

/**
 * IInz is the main interface for the IGiAI Internationalization (IInz) library.
 * It provides a framework for managing translations and language files.
 * The IInz interface is responsible for loading language files, managing language codes,
 * and providing access to translations through the IInzLang interface.
 */
public interface IInz extends IGiAIAnyObj {

	/**
	 *	The service singleton has to be thread-safe.
	 */
	@JSProperty
	static final IGiAIMtReference singleton = IGiAIMtReference.getService().getInstance(null);

	/**
	 *	Get the service singleton.
	 *
	 *	@return The service singleton.
	 */
	@JSExport
	public static IInz getService() {
		IInz ref = ((IInz)(singleton.get()));
		if (ref == null) {
			ref = new Inz();
			singleton.set(null, ref);
			ref = ((IInz)(singleton.get()));
		}
		return(ref);
	}

//    public static final String IGiAILIB_INZ_PATH = "/server.markhome.giai/v3_1/giai-core/src/main/resources/inz/langs/giaicore";
    public static final String IGiAILIB_INZ_PATH = "resource://inz/langs/giaicore";

    /**
     * The default language code used when no specific language is set.
     * This is typically "en" for English.
     */
    public static final String DEFAULT_LANG_CODE = "en";

	public static String systemLangCode = DEFAULT_LANG_CODE;

	/**
	 * The initial default effective language code handler returns the system language code.
	 */
	public static IInzEffectiveLangCodeCallback effectiveLangCode = new IInzEffectiveLangCodeCallback() {
																@Override
																public String getEffectiveLangCode() {
																	return(systemLangCode);
																}
															};

    /**
     * The language file path is a list of semicolon-separated path names to language file directories.
     * In each directory may be any number of 2 or 5 letter .properties files which are loaded on a per-language basis,
     * with the pre-".properties" portion of the file name used as the language code.
     * The built-in default path is "resource:server.markhome.giai.langs".  Although the only populated
     * language in that resource directory is "en", there is a hierarchy of accepted language codes and their fallbacks
     * defined with no actual translations in them, so the default for CFLib is to report all exceptions in English.
     */
    protected static final ArrayList<InzPathEntry> pathEntries = new ArrayList<>(new InzPathEntry(Inz.class, GiAILIB_INZ_PATH));

    /**
     * The language file entries matching the langPath.
     */
    protected static final ArrayList<InzEntry> entries = new ArrayList<>();

    /**
     * Set the callback hook for getting the current session's language id String.
     * 
     * @param callback
     * @return The previously registered callback
	 */
	@JSExport
    public static IInzEffectiveLangCodeCallback installEffectiveLangCodeCallback(IInzEffectiveLangCodeCallback callback) {
		if (callback == null) {
			return(effectiveLangCode);
		}
		else {
			IInzEffectiveLangCodeCallback ret = effectiveLangCode;
			effectiveLangCode = callback;
			return(ret);
		}
	}

    /**
     * Get the callback hook for getting the current session's language id String.
     * 
     * @return The IIInzEffectiveLangId callback that was most recently installed; initially null.
	 */
	@JSExport
    public static IInzEffectiveLangCodeCallback getEffectiveLangCodeCallback() {
		return(effectiveLangCode);
	}

    /**
     * Get the current effective language id.  If any exceptions are thrown by the most recently installed callback, the system language code is used. If that isn't valid, the language defaults to "en".
     * 
     * @return The current effective language id.
     *
     * public static String getEffectiveLangCode()
	 */
	@JSExport
	public static String getEffectiveLangCode() {
		String langcode;
		try {
			langcode = effectiveLangCode.getEffectiveLangCode();
		}
		catch(Throwable t) {
			langcode = getSystemLangCode();
		}
		return(langcode);
	}

    /**
     * Add a language path entry to the list of path entries, load and initialize it, and wire it for translations
	 *
     * @param pathEntry The IInzPathEntry to add.
     */
	@JSExport
    public static void addPathEntry(IInzPathEntry pathEntry) {
		if (pathEntry == null || pathEntry.getPath() == null || pathEntry.getPath().isEmpty()) {
			return;
		}
		for (IInzPathEntry entry: pathEntries) {
			if(entry.getPath().equals(pathEntry.getPath())) {
				return;
			}
		}
		pathEntries.add(0, pathEntry);
	}

    /**
     * Get the list of path entries.
     * This method returns the current list of IInzPathEntry objects.
     *
     * @return The list of IInzPathEntry objects.
     */
	@JSExport
    public static ArrayList<IInzPathEntry> getPathEntries() {
		return(new ArrayList<>(pathEntries));
	}

    /**
     * Load the language entries and their language translations from the path specified.
     * This method will clear existing entries if forceReload is true.
     * It will throw an InvalidStateException if the language path is not set or is empty.
     * It will throw an InvalidArgumentException if the path does not exist or is not a directory.
     * If any error occurs while loading the entries, it will throw a RuntimeException.
     *
     * @param forceReload If true, existing entries will be cleared before loading new ones.
     * @throws InvalidStateException if the language path is not set or is empty.
     * @throws InvalidArgumentException if the path does not exist or is not a directory.
     * @throws RuntimeException if an error occurs while loading the entries.
     * @see IInzEntry#loadLangs()
     * @see IInzLang
     * @see IInz#x(String, String)
     * @see IInzEntry
     * @see IInzLang#x(String)
     * 
     * This method is typically called to initialize the language entries before using the translation methods.
     * It allows for dynamic loading of language files from specified directories.
     * If the language path is not set, it will throw an exception to ensure that the user sets it before attempting to load entries.
     * The method supports reloading of entries by clearing existing ones if `forceReload` is true.
     * It iterates through each path in the semicolon-separated list, checking if the path exists and is a directory,
     * and then attempts to load language files from that directory.
     * If any path does not exist or is not a directory, it throws an InvalidArgumentException.
     * If an error occurs while loading the language files, it throws a RuntimeException with the error details.
     * The method ensures that all loaded entries are added to the `entries` list for later use in translations.
     * 
     * Example usage:
     * <pre>
     * IInz inz = new IInz();
     * inz.setLangPath("path/to/languages");
     * inz.loadLangEntries(true); // Load entries, clearing existing ones if any
     * String translation = inz.x("greeting", "en"); // Get translation for 'greeting' in English
     * </pre>
	 */
	@JSExport
    public static void loadLangEntries(boolean forceReload) {
        if (pathEntries == null || pathEntries.isEmpty()) {
            throw IGiAIInvalidStateException.getService().newInstance("Path entries are not set");
        }
        if (forceReload) {
            entries.clear(); // Clear existing entries if force reload is requested
        }
        if (entries.size() <= 1) {
            if (entries.isEmpty()) {
                entries.add(GiAILIB_INZ_ENTRY); // Ensure the CFLib InzEntry is present
            }
            for (int idx = 1; idx < pathEntries.size(); idx++) {
                InzPathEntry pathEntry = pathEntries.get(idx);
                if (pathEntry == null || pathEntry.getPath() == null || pathEntry.getPath().isEmpty()) {
                    throw IGiAIInvalidStateException.getService().newInstance("Path entry is not set for index: " + idx);
                }
                InzEntry entry = new InzEntry(pathEntry);
                try {
                    entry.loadLangs();
                    entries.add(entry);
                } catch (Exception e) {
                    throw IRuntimeException.getService().getInstance("Failed to load language entries from path: " + pathEntry.getPath(), e);
                }
            }
        }
    }

    /**
     * Get the current system language code.
     * This method returns the language code currently set for the system.
     *
     * @return The current system language code as a String.
     */
	@JSExport
    public static String getSystemLangCode() {
		return(systemLangCode);
	}

    /**
     * Set the current system language code.
     * @param langCode
     */
     public static void setSystemLangCode(String langCode) {
		if (langCode == null || langCode.isEmpty()) {
			return;
		}
		if (langCode.length() == 2 || (langCode.length() == 5 && langCode.charAt(2) == '-')) {
			systemLangCode = langCode.toLowerCase();
		}
		else {
			throw IMCFInvalidArgumentException.getService().getInstance(IInz.class, "setSystemLangCode", 1, "langCode", "Language code \"" + langCode + "\" must be a two or five character ISO language code", "Language code \"" + langCode + "\" must be a two or five character ISO language code");
		}
	}

    /**
     * Get a translation for a given key in the current system language, probing each of the path entries in order
     * until a non-null translation is found.  If no translation is found, it returns "!key!".
     * @param key The translation key to look up.
     * @return The translated String if found, or "!key!" if not found.
     * @throws InvalidArgumentException if the key is null or empty.
     * @see IInzEntry#x(String, String)
     * @see IInzLang#x(String)
     */
	@JSExport
    public static String x(String key) {
        if (key == null || key.isEmpty()) {
            throw IGiAIInvalidArgumentException.getService().newInstance("Key cannot be null or empty.");
        }
        return x(key, getEffectiveLangCode());
    }

    /**
     * Get a translation for a given key in the specified language, probing each of the path entries in order
     * until a non-null translation is found.  If no translation is found, it returns "!key!".
     * This method is case-insensitive for both the key and the language code.
     * @param key The translation key to look up.
     * @param langCode The language code to use for the translation.
     * @return The translated String if found, or "!key!" if not found.
     * @throws InvalidArgumentException if the key or language code is null or empty.
     * @see IInzEntry#x(String, String)
     * @see IInzLang#x(String)
	 */
	@JSExport
    public static String x(String key, String langCode) {
        if (key == null || key.isEmpty()) {
            throw IGiAIInvalidArgumentException.getService().newInstance("Key cannot be null or empty.");
        }
        if (langCode == null || langCode.isEmpty()) {
            throw IGiAIInvalidArgumentException.getService().newInstance("Language code cannot be null or empty.");
        }
        if (langCode.length() != 2 && !(langCode.length() == 5 && langCode.charAt(2) == '-')) {
            throw IGiAIInvalidArgumentException.getService().newInstance("Language code must be a 2-character or 5-character language code");
        }
        String lowerLangCode = langCode.toLowerCase();
        while (lowerLangCode != null) {
            for (int i = entries.size() - 1; i >= 0; i--) {
                InzEntry entry = entries.get(i);
                String translation = entry.x(key, lowerLangCode);
                if (translation != null) {
                    return translation; // Return the first non-null translation found
                }
            }
            if (lowerLangCode.length() == 5) {
                lowerLangCode = lowerLangCode.subString(0,1);
            }
            else {
                if ("en".equals(lowerLangCode)) {
                    lowerLangCode = null;
                }
                else {
                    lowerLangCode = "en";
                }
            }
        }
        // If no translation is found, return the key wrapped in exclamation marks
        return "!" + key + "!";
    }

    /**
     * Get a system English translation for a given key using resource path entries only.
     * @param key The translation key to look up.
     * @return The translated String if found, or "!key!" if not found.
     * @throws InvalidArgumentException if the key is null or empty.
     * @see IInzEntry#x(String, String)
     * @see IInzLang#x(String)
	 */
	@JSExport
    public static String s(String key) {
        if (key == null || key.isEmpty()) {
            throw IGiAIInvalidArgumentException.getService().newInstance("Key cannot be null or empty.");
        }
        for (int i = entries.size() - 1; i >= 0; i--) {
            InzEntry entry = entries.get(i);
            if (entry.getPathEntry().getClazz() != null && entry.getPathEntry().getPath().startsWith("resource:")) {
                String translation = entry.x(key, "en");
                if (translation != null) {
                    return translation; // Return the first non-null translation found
                }
            }
        }
        // If no translation is found, return the key wrapped in exclamation marks
        return "!" + key + "!";
    }
}
