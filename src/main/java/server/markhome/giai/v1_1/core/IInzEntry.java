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

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Properties;

/**
 * An IInzEntry contains all IInzLang entries for a given entry in the language path defined by IInz.langPath.
 * 
 * When IInz does the top-level translation search, it probes the IInzEntry data in path-order sequence until
 * it finds a match for the requested key.  If the key ultimately could not be found, it returns "!key!".
 * 
 * IInzEntry is not intended to be instantiated directly by users of IGiAI, but rather is used internally
 * by IInz to manage the language entries loaded from the properties files in the langPath.
 * 
 * @author Mark Stephen Sobkow
 * @see IInz
 * @see IInzLang
 */
public interface IInzEntry extends IGiAIAnyObj {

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
	public static IInzEntry getService() {
		IInzEntry ref = ((IInzEntry)(singleton.get()));
		if (ref == null) {
			ref = new InzEntry();
			singleton.set(null, ref);
			ref = ((IInzEntry)(singleton.get()));
		}
		return(ref);
	}

	/**
	 *	Get an instance that implements the service methods of the interface.
	 *
	 *	@return IInzEntry An instance of the interface.
	 */
	@JSExport
	public static IInzEntry InzEntry_getInstance() {
		IInzEntry retval = new InzEntry();
		return(retval);
	}

	/**
	 *	Get an instance that implements the service methods of the interface.
	 *
	 *	@return IInzEntry An instance of the interface.
	 */
	@JSExport
	public static IInzEntry InzEntry_getInstance(String pathName) {
		IInzEntry retval = new InzEntry(pathName);
		return(retval);
	}

	/**
     *	Construct an IInzEntry for the specified pathName, using it to open the directory specified as pathEntry,
     *	and then loading all the IInzLang entries from the properties files in that directory.
     * 
     *	@param IInzPathEntry pathEntry The path entry to construct the instance over; not allowed to be null.
	 *
	 *	@return IInzEntry An instance of the interface.
	 */
	@JSExport
	public static IInzEntry InzEntry_getInstance(IInzPathEntry pathEntry) {
		IInzEntry retval = new InzEntry(pathEntry);
		return(retval);
	}

    /**
     *	Construct an IInzEntry for the specified pathName, using it to open the directory specified as pathEntry,
     *	and then loading all the IInzLang entries from the properties files in that directory.
     * 
     *	@param IInzPathEntry pathEntry The path entry to construct the instance over; not allowed to be null.
	 *
	 *	@return IInzEntry An instance of the interface.
	 */
	@JSExport
    public IInzEntry getInstance(IInzPathEntry pathEntry);

	/**
	 *	Get the path name for an instance of the interface.
	 *
	 *	@return String The path name.
	 */
	@JSExport
	public static String InzEntry_getPathName(IInzEntry jthis) {
		if (jthis != null) {
			return(jthis.getPathName());
		}
		else {
			return(null);
		}
	}

	/**
	 *	Set the path name for an instance of the interface.
	 *
	 *	@param IInzEntry jthis A reference to the instance in question.
	 *	@param String expected The expected value of the current path name.
	 *	@param String value The path name to be applied.
	 *
	 *	@return String The path name of the instance, which might be different than either parameter.
	 */
	@JSExport
	public static String InzEntry_setPathName(IInzEntry jthis, String expected, String value) {
		if (jthis != null) {
			if(jthis.getPathName() == expected || (jthis.getPathName() != null && jthis.getPathName().equals(value))) {
				jthis.setPathName(expected, value);
				String retval = jthis.getPathName();
				return(retval);
			}
			else {
				return(null);
			}
		}
		else {
			return(null);
		}
	}

	/**
	 *	Get the path entry for an instance of the interface.
	 *
	 *	@return IInzPathEntry The path entry.
	 */
	@JSExport
	public static IInzPathEntry InzEntry_getPathEntry(IInzEntry jthis) {
		if (jthis != null) {
			return(jthis.getPathEntry());
		}
		else {
			return(null);
		}
	}

	/**
	 *	Set the path entry for an instance of the interface.
	 *
	 *	@param IInzEntry jthis A reference to the instance in question.
	 *	@param String expected The expected value of the current path entry.
	 *	@param String value The path entry to be applied.
	 *
	 *	@return String The path entry of the instance, which might be different than either parameter.
	 */
	@JSExport
	public static IInzPathEntry InzEntry_setPathEntry(IInzEntry jthis, IInzPathEntry expected, IInzPathEntry value) {
		if (jthis != null) {
			if(jthis.getPathEntry() == expected || (jthis.getPathEntry() != null && jthis.getPathEntry().equals(value))) {
				jthis.setPathEntry(expected, value);
				String retval = jthis.getPathEntry();
				return(retval);
			}
			else {
				return(null);
			}
		}
		else {
			return(null);
		}
	}

	/**
	 *	Get an instance that implements the service methods of the interface.
	 *
	 *	@return IInzEntry An instance of the interface.
	 */
	@JSExport
	public IInzEntry getInstance();

	/**
	 *	Get an instance that implements the service methods of the interface.
	 *
	 *	@param String pathName The path name to be searched.
	 *
	 *	@return IInzEntry An instance of the interface.
	 */
	@JSExport
	public IInzEntry getInstance(String pathName);

	/**
	 *	Get an instance that implements the service methods of the interface.
	 *
	 *	@param IInzPathEntry pathEntry The path entry to be searched.
	 *
	 *	@return IInzEntry An instance of the interface.
	 */
	@JSExport
	public IInzEntry getInstance(IInzPathEntry pathEntry);

    /**
     * Get the path name.
	 *
     * @return String The current path name.
     */
	@JSProperty
    public String getPathName();

    /**
     * Set the path name.
	 *
     * @param String expected The current path name.
     * @param String value The path name to apply.
	 *
     * @return String The new path name.
     */
	@JSProperty
    public String setPathName(String expected, String value);

    /**
     * Get the path entry.
	 *
     * @return IInzPathEntry The current path name.
     */
	@JSProperty
    public IInzPathEntry getPathEntry();

    /**
     * Set the path entry.
	 *
     * @param IInzPathEntry expected The current path name.
     * @param IInzPathEntry value The path name to apply.
	 *
     * @return IInzPathEntry The new path name.
     */
	@JSProperty
    public IInzPathEntry setPathEntry(IInzPathEntry expected, IInzPathEntry value);

    /**
     * Load all IInzLang entries from the properties files in the pathEntry directory.
     * Each properties file should be named with the language code (e.g., "en.properties" for English).
     * The IInzLang instances are stored in the langs map, keyed by their language code.
     * 
     * This method reads each properties file, validates the required properties,
     * and creates an IInzLang instance for each valid file. It also handles fallback languages
     * by linking them to their respective IInzLang instances.
     * 
     * If a properties file does not contain the required properties or has mismatched language codes,
     * an InvalidArgumentException is thrown.
     * 
     * In the case of resource entries, it expects to find a "propnames.txt" file that lists the names of the properties files.
     * 
     * @throws IOException if there is an error reading the directory or files.
     * @throws RuntimeException if there is an error loading the language files.
     * @throws InvalidArgumentException if a properties file is invalid or missing required properties.
     * @see IInzLang#LANG_CODE_PROP
     * @see IInzLang#ENGLISH_NAME_PROP
     * @see IInzLang#NLS_NAME_PROP
     * @see IInzLang#FALLBACK_LANG_PROP
     * @see IInzLang#setTranslations(Properties)
     * @see IInzLang#setFallbackLang(IInzLang)
     * 
     * Note: This method assumes that the properties files are well-formed and contain the required properties.
     * It does not handle malformed files or unexpected formats, which should be validated before calling this method.
	 */
	@JSExport
	public void loadLangs();

    /**
     * Load all IInzLang entries from the properties files in the pathEntry directory.
     * Each properties file should be named with the language code (e.g., "en.properties" for English).
     * The IInzLang instances are stored in the langs map, keyed by their language code.
     * 
     * This method reads each properties file, validates the required properties,
     * and creates an IInzLang instance for each valid file. It also handles fallback languages
     * by linking them to their respective IInzLang instances.
     * 
     * If a properties file does not contain the required properties or has mismatched language codes,
     * an InvalidArgumentException is thrown.
     * 
     * In the case of resource entries, it expects to find a "propnames.txt" file that lists the names of the properties files.
     * 
     * @throws IOException if there is an error reading the directory or files.
     * @throws RuntimeException if there is an error loading the language files.
     * @throws InvalidArgumentException if a properties file is invalid or missing required properties.
     * @see IInzLang#LANG_CODE_PROP
     * @see IInzLang#ENGLISH_NAME_PROP
     * @see IInzLang#NLS_NAME_PROP
     * @see IInzLang#FALLBACK_LANG_PROP
     * @see IInzLang#setTranslations(Properties)
     * @see IInzLang#setFallbackLang(IInzLang)
     * 
     * Note: This method assumes that the properties files are well-formed and contain the required properties.
     * It does not handle malformed files or unexpected formats, which should be validated before calling this method.
	 */
	@JSExport
    static public void GiAIInzEntry_loadLangs();

    /**
     * Search for a translation for the given key, starting with the specified language code.
     * If the key is not found in the specified language, it will search through the fallback languages
     * until it finds a match or exhausts all options.
     * 
     * @param key The translation key to search for.
     * @return The translation for the key, or "!?key?!" if not found in any language.
     */
	@JSExport
	public static String GiAIInzEntry_x(String key) {
		if (key == null || key.isEmpty() || key.isBlank()) {
			return(null);
		}
		String useLangCode = IInz.getSingleton().getEffectiveLangCode();
		HashMap<String, IInzLang> map = GiAIInzEntry_getLangs(this);
		if(map != null) {
			IInzLang lang = map.get(useLangCode);
			if(lang != null) {
				try {
					String retval = lang.x(key);
					return(retval);
				}
				catch(Throwable th) {
					// "Caught and ignored exception %1$s - %2$s"
					IGiAIConsoleLog.getSingleton().getLog().warn(IInz.getSingleton().x("giai.inzentry.warn.caughtignoredexception"), th.getClass().getSimpleName(), th.getMessage());
					return("!?" + key + "?!");
				}
			}
			else {
				return("!?" + key + "?!");
			}
		}
		else {
			return("!?" + key + "?!");
		}
	}

    /**
     * Search for a translation for the given key using the IInz.getEffectiveLangId() value.
     * 
     * @param key
     * @return
     */
	@JSExport
    public String x(String key);

    /**
     * Search for a translation for the given key, starting with the specified language code.
     * If the key is not found in the specified language, it will search through the fallback languages
     * until it finds a match or exhausts all options.
     * 
     * @param key The translation key to search for.
     * @param langCode The language code to start the search from.
     * @return The translation for the key, or "!?key?!" if not found in any language.
     */
	@JSExport
	public static String GiAIInzEntry_x(String key, String langCode) {
		if (key == null || key.isEmpty() || key.isBlank()) {
			return(null);
		}
		String useLangCode = langCode;
		if(useLangCode == null || useLangCode.isEmpty() || useLangCode.isBlank()) {
			useLangCode = IInz.getSingleton().getEffectiveLangCode();
		}
		HashMap<String, IInzLang> map = GiAIInzEntry_getLangs(this);
		if(map != null) {
			IInzLang lang = map.get(useLangCode);
			if(lang != null) {
				try {
					String retval = lang.x(key);
					return(retval);
				}
				catch(Throwable th) {
					// "Caught and ignored exception %1$s - %2$s"
					IGiAIConsoleLog.getSingleton().getLog().warn(IInz.getSingleton().x("giai.inzentry.warn.caughtignoredexception"), th.getClass().getSimpleName(), th.getMessage());
					return("!?" + key + "?!");
				}
			}
			else {
				return("!?" + key + "?!");
			}
		}
		else {
			return("!?" + key + "?!");
		}
	}

    /**
     * Search for a translation for the given key, starting with the specified language code.
     * If the key is not found in the specified language, it will search through the fallback languages
     * until it finds a match or exhausts all options.
     * 
     * @param key The translation key to search for.
     * @param langCode The language code to start the search from.
     * @return The translation for the key, or "!?key?!" if not found in any language.
     */
	@JSExport
    public String x(String key, String langCode);

    /**
     * Get the map of language codes to IInzLang instances for this IInzEntry.
     * 
	 *	@param IInzEntry jthis The instance to be evaluated
	 *
     *	@return A HashMap containing language codes and their corresponding IInzLang instances.
	 */
	@JSExport
    public static HashMap<String, IInzLang> GiAIInzEntry_getLangs(IInzEntry jthis);

    /**
     * Get the map of language codes to IInzLang instances for this IInzEntry.
     * 
     * @return A HashMap containing language codes and their corresponding IInzLang instances.
	 */
	@JSExport
    public HashMap<String, IInzLang> getLangs();

    /**
     * Get the IInzLang instance for the specified language code.
     * 
     * @param langCode The language code to retrieve the IInzLang instance for.
     * @return The IInzLang instance for the specified language code, or null if not found.
	 */
	@JSExport
    public static IInzLang GiAIInzEntry_getLang(String langCode);

    /**
     * Get the IInzLang instance for the specified language code.
     * 
     * @param langCode The language code to retrieve the IInzLang instance for.
     * @return The IInzLang instance for the specified language code, or null if not found.
	 */
	@JSExport
    public IInzLang getLang(String langCode);
}
