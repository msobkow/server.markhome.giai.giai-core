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

import java.math.*;
import java.time.*;
import java.util.*;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.time.format.DateTimeFormatter;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.text.StringEscapeUtils;

/**
 * IGiAIXmlUtil provides a wide variety of XML field parsers and formatters, which are also used for JSON data streaming. The XML String methods need to be redone to use a proper XML mapping library/package.
 *
 *	@since 2016
 *	@author Mark Sobkow (mark.sobkow@gmail.com)
 */
public interface IGiAIXmlFormatter extends IGiAIAnyObj {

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
	public static IGiAIXmlFormatter getService() {
		IGiAIXmlFormatter ref = ((IGiAIXmlFormatter)(singleton.get()));
		if (ref == null) {
			ref = new GiAIXmlFormatter();
			singleton.set(null, ref);
			ref = ((IGiAIXmlFormatter)(singleton.get()));
		}
		return(ref);
	}

	public final static Calendar localCalendar = new GregorianCalendar();
	public final static int localTZOffsetMillis = localCalendar.get(Calendar.ZONE_OFFSET);
	
	protected final static String S_emptyString = "";
	
	/**
	 *	Formatting for XML attribute content strings.
	**/

	public static LocalDate parseDate(String value) {
		if((value == null) || (value.length() == 0)) {
			return(null);
		}
		else {
			return(LocalDate.parse(value, DateTimeFormatter.ISO_DATE));
		}
	}

	public static LocalDate parseDate(String enFieldName, String xFieldName, String value) {
		final String S_ProcName = "parseDate";
		if((enFieldName == null) || (enFieldName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
			S_ProcName,
			1,
				"enFieldName");
		}
		if((value == null) || (value.length() == 0)) {
			return(null);
		}
		else {
			return LocalDate.parse(value, DateTimeFormatter.ISO_DATE);
		}
	}

	public static LocalTime parseTime(String value) {
		if((value == null) || (value.length() == 0)) {
			return(null);
		}
		else {
			return(LocalTime.parse(value, DateTimeFormatter.ISO_TIME));
		}
	}

	public static LocalTime parseTime(String enFieldName, String xFieldName, String value) {
		final String S_ProcName = "parseTime";
		if((enFieldName == null) || (enFieldName.length() <= 0)) {
			throw IGiAINullArgumentException.getInstance(IGiAIXmlUtil.class,
			S_ProcName,
			1,
				"enFieldName");
		}
		if((value == null) || (value.length() == 0)) {
			return(null);
		}
		else {
			return(LocalTime.parse(value, DateTimeFormatter.ISO_DATE));
		}
	}

	public static LocalDateTime parseTimestamp(String value) {
		if((value == null) || (value.length() == 0)) {
			return(null);
		}
		else {
			return(LocalDateTime.parse(value, DateTimeFormatter.ISO_DATE_TIME));
		}

	}

	public static LocalDateTime parseTimestamp(String enFieldName, String xFieldName, String value) {
		final String S_ProcName="parseTimestamp";
		if((enFieldName == null) || (enFieldName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
			S_ProcName,
			1,
				"enFieldName");
		}
		if((value == null) || (value.length() == 0)) {
			return(null);
		}
		else {
			return(LocalDateTime.parse(value, DateTimeFormatter.ISO_DATE_TIME));
		}

	}

	public static LocalDate parseTZDate(String value) {
		if((value == null) || (value.length() == 0)) {
			return(null);
		}
		else {
			return(LocalDate.parse(value, DateTimeFormatter.ISO_OFFSET_DATE));
		}

	}

	public static LocalDate parseTZDate(String enFieldName, String xFieldName, String value) {
		final String S_ProcName = "parseTZDate";
		if((enFieldName == null) || (enFieldName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
			S_ProcName,
			1,
				"enFieldName");
		}
		if((value == null) || (value.length() == 0)) {
			return(null);
		}
		else {
			return(LocalDate.parse(value, DateTimeFormatter.ISO_OFFSET_DATE));
		}

	}

	public static LocalTime parseTZTime(String value) {
		if((value == null) || (value.length() == 0)) {
			return(null);
		}
		else {
			return(LocalTime.parse(value, DateTimeFormatter.ISO_OFFSET_TIME));
		}
	}

	public static LocalTime parseTZTime(String enFieldName, String xFieldName, String value) {
		final String S_ProcName = "parseTZTime";
		if((enFieldName == null) || (enFieldName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
			S_ProcName,
			1,
				"enFieldName");
		}
		if((value == null) || (value.length() == 0)) {
			return(null);
		}
		else {
			return(LocalTime.parse(value, DateTimeFormatter.ISO_OFFSET_TIME));
		}
	}

	public static LocalDateTime parseTZTimestamp(String value) {
		if((value == null) || (value.length() == 0)) {
			return(null);
		}
		else {
			return(LocalDateTime.parse(value, DateTimeFormatter.ISO_OFFSET_DATE_TIME));
		}
	}

	public static LocalDateTime parseTZTimestamp(String enFieldName, String xFieldName, String value) {
		final String S_ProcName = "parseTZTimestamp";
		if((enFieldName == null) || (enFieldName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
			S_ProcName,
			1,
				"enFieldName");
		}
		if((value == null) || (value.length() == 0)) {
			return(null);
		}
		else {
			return(LocalDateTime.parse(value, DateTimeFormatter.ISO_OFFSET_DATE_TIME));
		}
	}

	public static String formatBoolean(boolean val) {
		final String S_False = "false";
		final String S_True = "true";
		String retval;
		if(val) {
			retval = S_True;
		}
		else {
			retval = S_False;
		}
		return(retval);
	}

	public static String formatBlob(byte[] val) {
		final String S_ProcName = "formatBlob";
		if(val == null) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
					"val");
		}
		byte[] encoded = Base64.encodeBase64(val);
		String retval = new String(encoded);
		return(retval);
	}
	
	public static String formatInt16(short val) {
		String retval = Short.toString(val);
		return(retval);
	}

	public static String formatInt32(int val) {
		String retval = Integer.toString(val);
		return(retval);
	}

	public static String formatInt64(long val) {
		String retval = Long.toString(val);
		return(retval);
	}

	public static String formatUInt16(int val) {
		final String S_ProcName = "formatUInt16";
		if(val < 0) {
			throw IGiAIArgumentUnderflowException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
					"val",
					val,
					0);
		}
		String retval = Integer.toString(val);
		return(retval);
	}

	public static String formatUInt32(long val) {
		String retval = Long.toString(val);
		return(retval);
	}

	public static String formatUInt64(BigDecimal val) {
		final String S_ProcName = "formatUInt64";
		if(val == null) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
					"val");
		}
		String retval = val.toString();
		return(retval);
	}

	public static String formatFloat(float val) {
		final DecimalFormat fmt = new DecimalFormat("#################################################################################################################################0.##################################################################################################################################");
		String retval = fmt.format(val);
		return(retval);
	}

	public static String formatDouble(double val) {
		final DecimalFormat fmt = new DecimalFormat("#########################################################################################################################################################################################################################################################################################################################################0.##########################################################################################################################################################################################################################################################################################################################################");
		String retval = fmt.format(val);
		return(retval);
	}

	public static String formatNumber(BigDecimal val) {
		final String S_ProcName = "formatNumber";
		final DecimalFormat fmt = new DecimalFormat("#########################################################################################################################################################################################################################################################################################################################################0.#########################################################################################################################################################################################################################################################################################################################################");
		if(val == null) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
					"val");
		}
		String retval = fmt.format(val);
		return(retval);
	}

	public static String formatXmlString(String str) {
		final String S_ProcName = "formatXmlString";
		if(str == null) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
			S_ProcName,
			1,
				"str");
		}
		else {
			return(StringEscapeUtils.escapeXml11(str));
		}
	}

	public static String formatXmlStringWhitespacePreserve(String str) {
		final String S_ProcName = "formatXmlStringWhitespacePreserve";
		if(str == null) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
			S_ProcName,
			1,
				"str");
		}
		else {
			return(StringEscapeUtils.escapeXml11(str));
		}
	}

	public static String formatDate(LocalDate cal) {
		final String S_ProcName = "formatDate";
		if(cal == null) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
			S_ProcName,
			1,
				"cal");
		}
		else {
			return(cal.format(DateTimeFormatter.ISO_DATE));
		}
	}

	public static String formatTime(LocalTime cal) {
		final String S_ProcName = "formatTime";
		if(cal == null) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
					"cal");
		}
		else {
			return(cal.format(DateTimeFormatter.ISO_TIME));
		}
	}

	public static String formatTimestamp(LocalDateTime cal) {
		final String S_ProcName = "formatTimestamp";
		if(cal == null) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName, 
				1,
					"cal");
		}
		else {
			return(cal.format(DateTimeFormatter.ISO_DATE_TIME));
		}
	}

	public static String formatTZDate(LocalDate cal) {
		final String S_ProcName = "formatTZDate";
		if(cal == null) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
					"cal");
		}
		else {
			return(cal.format(DateTimeFormatter.ISO_OFFSET_DATE));
		}
	}

	public static String formatTZTime(LocalTime cal) {
		final String S_ProcName = "formatTZTime";
		if(cal == null) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
					"cal");
		}
		else {
			return(cal.format(DateTimeFormatter.ISO_OFFSET_TIME));
		}
	}

	public static String formatTZTimestamp(LocalDateTime cal) {
		final String S_ProcName = "formatTZTimestamp";
		if(cal == null) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
					"cal");
		}
		else {
			return(cal.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME));
		}
	}

	public static String formatUuid(UUID val) {
		final String S_ProcName = "formatUuid";
		if(val == null) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
					"val");
		}
		String retval = val.toString();
		return(retval);
	}

	/**
	 *	Formatting for Required XML attributes.
	**/
	
	public static String formatRequiredBoolean(String separator, String attrName, boolean val) {
		final String S_ProcName = "formatRequiredBoolean";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval = ((separator != null) ? separator : S_emptyString) + attrName + "=\"" + formatBoolean(val) + "\"";
		return(retval);
	}

	public static String formatRequiredBlob(String separator, String attrName, byte[] val) {
		final String S_ProcName = "formatRequiredBlob";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval = ((separator != null) ? separator : S_emptyString) + attrName + "=\"" + formatBlob(val) + "\"";
		return(retval);
	}
	
	public static String formatRequiredInt16(String separator, String attrName, short val) {
		final String S_ProcName = "formatRequiredInt16";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval = ((separator != null) ? separator : S_emptyString) + attrName + "=\"" + formatInt16(val) + "\"";
		return(retval);
	}

	public static String formatRequiredInt32(String separator, String attrName, int val) {
		final String S_ProcName = "formatRequiredInt32";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval = ((separator != null) ? separator : S_emptyString) + attrName + "=\"" + formatInt32(val) + "\"";
		return(retval);
	}

	public static String formatRequiredInt64(String separator, String attrName, long val) {
		final String S_ProcName = "formatRequiredInt64";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval = ((separator != null) ? separator : S_emptyString) + attrName + "=\"" + formatInt64(val) + "\"";
		return(retval);
	}

	public static String formatRequiredUInt16(String separator, String attrName, int val) {
		final String S_ProcName = "formatRequiredUInt16";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval = ((separator != null) ? separator : S_emptyString) + attrName + "=\"" + formatUInt16(val) + "\"";
		return(retval);
	}

	public static String formatRequiredUInt32(String separator, String attrName, long val) {
		final String S_ProcName = "formatRequiredUInt32";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval = ((separator != null) ? separator : S_emptyString) + attrName + "=\"" + formatUInt32(val) + "\"";
		return(retval);
	}

	public static String formatRequiredUInt64(String separator, String attrName, BigDecimal val) {
		final String S_ProcName = "formatRequiredUInt64";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval = ((separator != null) ? separator : S_emptyString) + attrName + "=\"" + formatUInt64(val) + "\"";
		return(retval);
	}

	public static String formatRequiredFloat(String separator, String attrName, float val) {
		final String S_ProcName = "formatRequiredFloat";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval = ((separator != null) ? separator : S_emptyString) + attrName + "=\"" + formatFloat(val) + "\"";
		return(retval);
	}

	public static String formatRequiredDouble(String separator, String attrName, double val) {
		final String S_ProcName = "formatRequiredDouble";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval = ((separator != null) ? separator : S_emptyString) + attrName + "=\"" + formatDouble(val) + "\"";
		return(retval);
	}

	public static String formatRequiredNumber(String separator, String attrName, BigDecimal val) {
		final String S_ProcName = "formatRequiredNumber";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval = ((separator != null) ? separator : S_emptyString) + attrName + "=\"" + formatNumber(val) + "\"";
		return(retval);
	}

	public static String formatRequiredXmlString(String separator, String attrName, String str) {
		final String S_ProcName = "formatRequiredXmlString";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval = ((separator != null) ? separator : S_emptyString) + attrName + "=\"" + formatXmlString(str) + "\"";
		return(retval);
	}

	public static String formatRequiredDate(String separator, String attrName, LocalDate cal) {
		final String S_ProcName = "formatRequiredDate";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval = ((separator != null) ? separator : S_emptyString) + attrName + "=\"" + formatDate(cal) + "\"";
		return(retval);
	}

	public static String formatRequiredTime(String separator, String attrName, LocalTime cal) {
		final String S_ProcName = "formatRequiredTime";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval = ((separator != null) ? separator : S_emptyString) + attrName + "=\"" + formatTime(cal) + "\"";
		return(retval);
	}

	public static String formatRequiredTimestamp(String separator, String attrName, LocalDateTime cal) {
		final String S_ProcName = "formatRequiredTimestamp";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval = ((separator != null) ? separator : S_emptyString) + attrName + "=\"" + formatTimestamp(cal) + "\"";
		return(retval);
	}

	public static String formatRequiredTZDate(String separator, String attrName, LocalDate cal) {
		final String S_ProcName = "formatRequiredTZDate";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval = ((separator != null) ? separator : S_emptyString) + attrName + "=\"" + formatTZDate(cal) + "\"";
		return(retval);
	}

	public static String formatRequiredTZTime(String separator, String attrName, LocalTime cal) {
		final String S_ProcName = "formatRequiredTZTime";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval = ((separator != null) ? separator : S_emptyString) + attrName + "=\"" + formatTZTime(cal) + "\"";
		return(retval);
	}

	public static String formatRequiredTZTimestamp(String separator, String attrName, LocalDateTime cal) {
		final String S_ProcName = "formatRequiredTZTimestamp";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval = ((separator != null) ? separator : S_emptyString) + attrName + "=\"" + formatTZTimestamp(cal) + "\"";
		return(retval);
	}

	public static String formatRequiredUuid(String separator, String attrName, UUID val) {
		final String S_ProcName = "formatRequiredUuid";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval = ((separator != null) ? separator : S_emptyString) + attrName + "=\"" + formatUuid(val) + "\"";
		return(retval);
	}

	/**
	 *	Formatting for Optional XML attributes.
	**/
	
	public static String formatOptionalBoolean(String separator, String attrName, Boolean val) {
		final String S_ProcName = "formatOptionalBoolean";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval;
		if(val != null) {
			retval = formatRequiredBoolean(separator, attrName, val.booleanValue());
		}
		else {
			retval = S_emptyString;
		}
		return(retval);
	}

	public static String formatOptionalBlob(String separator, String attrName, byte[] val) {
		final String S_ProcName = "formatOptionalBlob";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval;
		if(val != null) {
			retval = formatRequiredBlob(separator, attrName, val);
		}
		else {
			retval = S_emptyString;
		}
		return(retval);
	}
	
	public static String formatOptionalInt16(String separator, String attrName, Short val) {
		final String S_ProcName = "formatOptionalInt16";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval;
		if(val != null) {
			retval = formatRequiredInt16(separator, attrName, val.shortValue());
		}
		else {
			retval = S_emptyString;
		}
		return(retval);
	}

	public static String formatOptionalInt32(String separator, String attrName, Integer val) {
		final String S_ProcName = "formatOptionalInt32";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval;
		if(val != null) {
			retval = formatRequiredInt32(separator, attrName, val.intValue());
		}
		else {
			retval = S_emptyString;
		}
		return(retval);
	}

	public static String formatOptionalInt64(String separator, String attrName, Long val) {
		final String S_ProcName = "formatOptionalInt64";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval;
		if(val != null) {
			retval = formatRequiredInt64(separator, attrName, val.longValue());
		}
		else {
			retval = S_emptyString;
		}
		return(retval);
	}

	public static String formatOptionalUInt16(String separator, String attrName, Integer val) {
		final String S_ProcName = "formatOptionalUInt16";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval;
		if(val != null) {
			retval = formatRequiredUInt16(separator, attrName, val.intValue());
		}
		else {
			retval = S_emptyString;
		}
		return(retval);
	}

	public static String formatOptionalUInt32(String separator, String attrName, Long val) {
		final String S_ProcName = "formatOptionalUInt32";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval;
		if(val != null) {
			retval = formatRequiredUInt32(separator, attrName, val.longValue());
		}
		else {
			retval = S_emptyString;
		}
		return(retval);
	}

	public static String formatOptionalUInt64(String separator, String attrName, BigDecimal val) {
		final String S_ProcName = "formatOptionalUInt64";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval;
		if(val != null) {
			retval = formatRequiredUInt64(separator, attrName, val);
		}
		else {
			retval = S_emptyString;
		}
		return(retval);
	}

	public static String formatOptionalFloat(String separator, String attrName, Float val) {
		final String S_ProcName = "formatOptionalFloat";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval;
		if(val != null) {
			retval = formatRequiredFloat(separator, attrName, val.floatValue());
		}
		else {
			retval = S_emptyString;
		}
		return(retval);
	}

	public static String formatOptionalDouble(String separator, String attrName, Double val) {
		final String S_ProcName = "formatOptionalDouble";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval;
		if(val != null) {
			retval = formatRequiredDouble(separator, attrName, val.doubleValue());
		}
		else {
			retval = S_emptyString;
		}
		return(retval);
	}

	public static String formatOptionalNumber(String separator, String attrName, BigDecimal val) {
		final String S_ProcName = "formatOptionalNumber";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval;
		if(val != null) {
			retval = formatRequiredNumber(separator, attrName, val);
		}
		else {
			retval = S_emptyString;
		}
		return(retval);
	}

	public static String formatOptionalXmlString(String separator, String attrName, String str) {
		final String S_ProcName = "formatOptionalXmlString";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval;
		if(str != null) {
			retval = formatRequiredXmlString(separator, attrName, str);
		}
		else {
			retval = S_emptyString;
		}
		return(retval);
	}

	public static String formatOptionalDate(String separator, String attrName, LocalDate cal) {
		final String S_ProcName = "formatOptionalDate";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval;
		if(cal != null) {
			retval = formatRequiredDate(separator, attrName, cal);
		}
		else {
			retval = S_emptyString;
		}
		return(retval);
	}

	public static String formatOptionalTime(String separator, String attrName, LocalTime cal) {
		final String S_ProcName = "formatOptionalTime";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval;
		if(cal != null) {
			retval = formatRequiredTime(separator, attrName, cal);
		}
		else {
			retval = S_emptyString;
		}
		return(retval);
	}

	public static String formatOptionalTimestamp(String separator, String attrName, LocalDateTime cal) {
		final String S_ProcName = "formatOptionalTimestamp";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval;
		if(cal != null) {
			retval = formatRequiredTimestamp(separator, attrName, cal);
		}
		else {
			retval = S_emptyString;
		}
		return(retval);
	}

	public static String formatOptionalTZDate(String separator, String attrName, LocalDate cal) {
		final String S_ProcName = "formatOptionalTZDate";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval;
		if(cal != null) {
			retval = formatRequiredTZDate(separator, attrName, cal);
		}
		else {
			retval = S_emptyString;
		}
		return(retval);
	}

	public static String formatOptionalTZTime(String separator, String attrName, LocalTime cal) {
		final String S_ProcName = "formatOptionalTZTime";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval;
		if(cal != null) {
			retval = formatRequiredTZTime(separator, attrName, cal);
		}
		else {
			retval = S_emptyString;
		}
		return(retval);
	}

	public static String formatOptionalTZTimestamp(String separator, String attrName, LocalDateTime cal) {
		final String S_ProcName = "formatOptionalTZTimestamp";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval;
		if(cal != null) {
			retval = formatRequiredTZTimestamp(separator, attrName, cal);
		}
		else {
			retval = S_emptyString;
		}
		return(retval);
	}

	public static String formatOptionalUuid(String separator, String attrName, UUID val) {
		final String S_ProcName = "formatOptionalUuid";
		if((attrName == null) || (attrName.length() <= 0)) {
			throw IGiAINullArgumentException.getService().getInstance(IGiAIXmlUtil.class,
				S_ProcName,
				1,
				"attrName");
		}
		String retval;
		if(val != null) {
			retval = formatRequiredUuid(separator, attrName, val);
		}
		else {
			retval = S_emptyString;
		}
		return(retval);
	}
	
}
