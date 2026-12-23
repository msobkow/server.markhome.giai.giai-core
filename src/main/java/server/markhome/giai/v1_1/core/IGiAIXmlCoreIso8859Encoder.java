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

import java.text.StringCharacterIterator;

/**
 *	The XmlCoreIso8859Encoder converts native strings and characters
 *	to HTML/XML escaped text.
 *
 *	@since 2016
 *	@author Mark Sobkow (mark.sobkow@gmail.com)
 */
public interface IGiAIXmlCoreIso8859Encoder extends IGiAIAnyObj {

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
	public static IGiAIXmlCoreIso8859Encoder getService() {
		IGiAIXmlCoreIso8859Encoder ref = ((IGiAIXmlCoreIso8859Encoder)(singleton.get()));
		if (ref == null) {
			ref = new GiAIXmlCoreIso8859Encoder();
			singleton.set(null, ref);
			ref = ((IGiAIXmlCoreIso8859Encoder)(singleton.get()));
		}
		return(ref);
	}


	/**
	 *	Encode a character code as an HTML/XML escape sequence.
	 *
	 *	@param		ic	The integer character code to encode.
	 *	@returns	The "&amp;#9999;" escape sequence for the character code.
	 */
	@JSExport
	public static String xmlEscape(int ic) {
		if((ic < 0) || (ic > 65536)) {
			throw IAssertionError.getService().getInstance("Character code " + Integer.toString(ic) + " not in range 0..65536");
		}

		String retval = new String("&#" + Integer.toString(ic) + ";");
		return(retval);
	}

	/**
	 *	Encode acharacter as an HTML/XML escape sequence.
	 *
	 *	@param		c	The character to encode.
	 *	@returns	The "&amp;#9999;" escape sequence for the character code.
	 */
	@JSExport
	public static String xmlEscape(char c) {
		int ic = (int)c;
		String retval = xmlEscape(ic);
		return(retval);
	}

	/**
	 *	Convert a character code for XML/HTML.
	 *	<P>
	 *	Readable encodings such as "&quot;quot;" are used where portable,
	 *	otherwise unicode escapes are used.
	 *
	 *	@param		ic	The integer character code to encode.
	 *	@returns	The most readable XML encoding of the character available.
	 */
	@JSExport
	public static String xmlString(int ic) {
		if(ToXml == null) {
			init();
		}

		String retval;

		if((ic >= 0) && (ic <= 0377)) {
			retval = ToXml[ic].map;
		}
		else {
			retval = xmlEscape(ic);
		}

		return(retval);
	}


	/**
	 *	Convert a character for XML/HTML.
	 *	<P>
	 *	Readable encodings such as "&quot;quot;" are used where portable,
	 *	otherwise unicode escapes are used.
	 *
	 *	@param		c	The character to encode.
	 *	@returns	The most readable XML encoding of the character available.
	 */
	@JSExport
	public static String xmlString(char c) {
		int ic = (int)c;
		String retval = xmlString(ic);
		return(retval);
	}


	/**
	 *	Encode a string for HTML/XML body.
	 *	<P>
	 *	This method returns a string with special characters encoded
	 *	for HTML/XML, such as <tt>&amp;</tt> mapping to <tt>&amp;amp;</tt>.
	 *	<p>
	 *	Unlike the full encoding of xmlString, single and double quotes
	 *	that would interfere with HTML/XML attribute bodies are not
	 *	encoded.
	 *
	 *	@param	str		The string to be encoded.
	 *	@returns	The XML/HTML encoded version of the string.
	 */
	@JSExport
	public static String xmlBodyString(String str) {
		
		if(str == null) {
			return(null);
		}

		StringBuffer retval = new StringBuffer();

		if(str != null) {
			int len = str.length();
			if(len > 0) {
				char cur = '\0';
				int idx = 0;
				StringCharacterIterator	cursor = new StringCharacterIterator(str);

				retval.ensureCapacity(2 * len);

				idx = 0;
				cur = cursor.current();

				while(idx < len) {

					if(idx > 0) {
						cur = cursor.next();
					}
					idx ++;

					switch(cur) {
						case '\"':	retval.append(cur);	break;
						case '\'':	retval.append(cur);	break;
						default:	retval.append(xmlString(cur));	break;
					}
				}
			}
		}

		return(retval.toString());
	}

	/**
	 *	Encode a string for HTML/XML.
	 *	<P>
	 *	This method returns a string with special characters encoded
	 *	for HTML/XML, such as <tt>&amp;</tt> mapping to <tt>&amp;amp;</tt>.
	 *
	 *	@param	str		The string to be encoded.
	 *	@returns	The XML/HTML encoded version of the string.
	 */
	@JSExport
	public static String xmlAttrString(String str) {
		
		if(str == null) {
			return(null);
		}

		StringBuffer			retval = new StringBuffer();

		if(str != null) {
			int len = str.length();
			if(len > 0) {
				char cur = '\0';
				int idx = 0;
				StringCharacterIterator	cursor = new StringCharacterIterator(str);

				retval.ensureCapacity(2 * len);

				idx = 0;
				cur = cursor.current();

				while(idx < len) {

					if(idx > 0) {
						cur = cursor.next();
					}
					idx ++;

					retval.append(xmlString(cur));
				}
			}
		}

		return(retval.toString());
	}


	/**
	 *	Encode an escape string for HTML/XML.
	 *	<P>
	 *	This method returns a string with special characters encoded
	 *	for HTML/XML, such as <tt>&amp;</tt> mapping to <tt>&amp;amp;</tt>.
	 *	<P>
	 *	Escape strings include 
	 *
	 *	@param	str		The string to be encoded.
	 *	@returns	The XML/HTML encoded version of the string.
	 */
	@JSExport
	public static String xmlEscapeString(String str) {
		
		if(str == null) {
			return(null);
		}

		StringBuffer retval = new StringBuffer();

		if(str != null) {
			int len = str.length();
			if(len > 0) {
				char cur = '\0';
				boolean handleEscape = false;
				int idx = 0;
				StringCharacterIterator	cursor = new StringCharacterIterator(str);

				retval.ensureCapacity(2 * len);

				idx = 0;
				cur = cursor.current();

				while(idx < len) {

					if(idx > 0) {
						cur = cursor.next();
					}
					idx ++;

					if(handleEscape) {
						switch(cur) {
							case '\\':
								handleEscape = false;
								retval.append('\\');
								continue;
							case '\"':
								handleEscape = false;
								retval.append("&quot;");
								continue;
							case '\'':
								handleEscape = false;
								retval.append("&squot;");
								continue;
							case 'b':
								handleEscape = false;
								retval.append('\b');
								continue;
							case 'f':
								handleEscape = false;
								retval.append('\f');
								continue;
							case 'n':
								handleEscape = false;
								retval.append('\n');
								continue;
							case 'r':
								handleEscape = false;
								retval.append('\r');
								continue;
							case 't':
								handleEscape = false;
								retval.append('\t');
								continue;
							default:
								handleEscape = false;
								retval.append(xmlString('\\'));
								// Not special, so we want normal XML encoding of the character
								break;
						}
					}

					if(cur == '\\') {
						handleEscape = true;
						continue;
					}

					retval.append(xmlString(cur));
				}

				if(handleEscape) {
					// Dangling backslash
					handleEscape = false;
					retval.append(xmlString('\\'));
				}
			}
		}

		return(retval.toString());
	}

	@JSExport
	public static void release() {
		ToXml = null;
	}

	@JSExport
	public static void init() {

		if(ToXml != null) {
			// throw IAssertionError.getService().getInstance("OmxIso8859Xml already initialized!");
			return;
		}

		int		idx;
		char	ca[] = new char[1];

		ToXml = new IGiAIXmlCoreIso8859Encoder[256];

		for(idx = 0x00; idx <= 0xFF; idx++) {
			ToXml[idx] = new IGiAIXmlCoreIso8859Encoder();
			ToXml[idx].ch = (char)idx;
			ToXml[idx].len = 0;
			ToXml[idx].map = null;
		}
		
		/* XML does not allow NUL chars, so we use spaces */
		/* ISO 8859-1 Character Codes 0..15 */
		ToXml[0x00].map = new String(" ");
		ToXml[0x01].map = xmlEscape(0x01);
		ToXml[0x02].map = xmlEscape(0x02);
		ToXml[0x03].map = xmlEscape(0x03);
		ToXml[0x04].map = xmlEscape(0x04);
		ToXml[0x05].map = xmlEscape(0x05);
		ToXml[0x06].map = xmlEscape(0x06);
		ToXml[0x07].map = xmlEscape(0x07);
		ToXml[0x08].map = xmlEscape(0x08);
		// { 0x09, 1, { 0x09, 0x00 } },
		// { 0x0A, 1, { 0x0A, 0x00 } },
		ToXml[0x0B].map = xmlEscape(0x0B);
		ToXml[0x0C].map = xmlEscape(0x0C);
		// { 0x0D, 1, { 0x0D, 0x00 } },
		ToXml[0x0E].map = xmlEscape(0x0E);
		ToXml[0x0F].map = xmlEscape(0x0F);

		/* ISO 8859-1 Character Codes 16..31 */
		ToXml[0x10].map = xmlEscape(0x10);
		ToXml[0x11].map = xmlEscape(0x11);
		ToXml[0x12].map = xmlEscape(0x12);
		ToXml[0x13].map = xmlEscape(0x13);
		ToXml[0x14].map = xmlEscape(0x14);
		ToXml[0x15].map = xmlEscape(0x15);
		ToXml[0x16].map = xmlEscape(0x16);
		ToXml[0x17].map = xmlEscape(0x17);
		ToXml[0x18].map = xmlEscape(0x18);
		ToXml[0x19].map = xmlEscape(0x19);
		ToXml[0x1A].map = xmlEscape(0x1A);
		ToXml[0x1B].map = xmlEscape(0x1B);
		ToXml[0x1C].map = xmlEscape(0x1C);
		ToXml[0x1D].map = xmlEscape(0x1D);
		ToXml[0x1E].map = xmlEscape(0x1E);
		ToXml[0x1F].map = xmlEscape(0x1F);

		/* ISO 8859-1 Character Codes 32..47 */
		// { 0x20, 1, { 0x20, 0x00 } },
		// { 0x21, 1, { 0x21, 0x00 } },
		ToXml[0x22].map = new String("&quot;");
		// { 0x23, 1, { 0x23, 0x00 } },
		// { 0x24, 1, { 0x24, 0x00 } },
		// { 0x25, 1, { 0x25, 0x00 } },
		ToXml[0x26].map = new String("&amp;");
		// { 0x27, 1, { 0x27, 0x00 } },
		// { 0x28, 1, { 0x28, 0x00 } },
		//	{ 0x29, 1, { 0x29, 0x00 } },
		//	{ 0x2A, 1, { 0x2A, 0x00 } },
		//	{ 0x2B, 1, { 0x2B, 0x00 } },
		//	{ 0x2C, 1, { 0x2C, 0x00 } },
		//	{ 0x2D, 1, { 0x2D, 0x00 } },
		//	{ 0x2E, 1, { 0x2E, 0x00 } },
		//	{ 0x2F, 1, { 0x2F, 0x00 } },

		/* ISO 8859-1 Character Codes 48..63 */
		//	{ 0x30, 1, { 0x30, 0x00 } },
		//	{ 0x31, 1, { 0x31, 0x00 } },
		//	{ 0x32, 1, { 0x32, 0x00 } },
		//	{ 0x33, 1, { 0x33, 0x00 } },
		//	{ 0x34, 1, { 0x34, 0x00 } },
		//	{ 0x35, 1, { 0x35, 0x00 } },
		//	{ 0x36, 1, { 0x36, 0x00 } },
		//	{ 0x37, 1, { 0x37, 0x00 } },
		//	{ 0x38, 1, { 0x38, 0x00 } },
		//	{ 0x39, 1, { 0x39, 0x00 } },
		//	{ 0x3A, 1, { 0x3A, 0x00 } },
		//	{ 0x3B, 1, { 0x3B, 0x00 } },
		ToXml[0x3C].map = new String("&lt;");
		//	{ 0x3D, 1, { 0x3D, 0x00 } },
		ToXml[0x3E].map = new String("&gt;");
		//	{ 0x3F, 1, { 0x3F, 0x00 } },

		/* ISO 8859-1 Character Codes 64..79 */
		//	{ 0x40, 1, { 0x40, 0x00 } },
		//	{ 0x41, 1, { 0x41, 0x00 } },
		//	{ 0x42, 1, { 0x42, 0x00 } },
		//	{ 0x43, 1, { 0x43, 0x00 } },
		//	{ 0x44, 1, { 0x44, 0x00 } },
		//	{ 0x45, 1, { 0x45, 0x00 } },
		//	{ 0x46, 1, { 0x46, 0x00 } },
		//	{ 0x47, 1, { 0x47, 0x00 } },
		//	{ 0x48, 1, { 0x48, 0x00 } },
		//	{ 0x49, 1, { 0x49, 0x00 } },
		//	{ 0x4A, 1, { 0x4A, 0x00 } },
		//	{ 0x4B, 1, { 0x4B, 0x00 } },
		//	{ 0x4C, 1, { 0x4C, 0x00 } },
		//	{ 0x4D, 1, { 0x4D, 0x00 } },
		//	{ 0x4E, 1, { 0x4E, 0x00 } },
		//	{ 0x4F, 1, { 0x4F, 0x00 } },

		/* ISO 8859-1 Character Codes 80..95 */
		//	{ 0x50, 1, { 0x50, 0x00 } },
		//	{ 0x51, 1, { 0x51, 0x00 } },
		//	{ 0x52, 1, { 0x52, 0x00 } },
		//	{ 0x53, 1, { 0x53, 0x00 } },
		//	{ 0x54, 1, { 0x54, 0x00 } },
		//	{ 0x55, 1, { 0x55, 0x00 } },
		//	{ 0x56, 1, { 0x56, 0x00 } },
		//	{ 0x57, 1, { 0x57, 0x00 } },
		//	{ 0x58, 1, { 0x58, 0x00 } },
		//	{ 0x59, 1, { 0x59, 0x00 } },
		//	{ 0x5A, 1, { 0x5A, 0x00 } },
		//	{ 0x5B, 1, { 0x5B, 0x00 } },
		//	{ 0x5C, 1, { 0x5C, 0x00 } },
		//	{ 0x5D, 1, { 0x5D, 0x00 } },
		//	{ 0x5E, 1, { 0x5E, 0x00 } },
		//	{ 0x5F, 1, { 0x5F, 0x00 } },

		/* ISO 8859-1 Character Codes 96..111 */
		//	{ 0x60, 1, { 0x60, 0x00 } },
		//	{ 0x61, 1, { 0x61, 0x00 } },
		//	{ 0x62, 1, { 0x62, 0x00 } },
		//	{ 0x63, 1, { 0x63, 0x00 } },
		//	{ 0x64, 1, { 0x64, 0x00 } },
		//	{ 0x65, 1, { 0x65, 0x00 } },
		//	{ 0x66, 1, { 0x66, 0x00 } },
		//	{ 0x67, 1, { 0x67, 0x00 } },
		//	{ 0x68, 1, { 0x68, 0x00 } },
		//	{ 0x69, 1, { 0x69, 0x00 } },
		//	{ 0x6A, 1, { 0x6A, 0x00 } },
		//	{ 0x6B, 1, { 0x6B, 0x00 } },
		//	{ 0x6C, 1, { 0x6C, 0x00 } },
		//	{ 0x6D, 1, { 0x6D, 0x00 } },
		//	{ 0x6E, 1, { 0x6E, 0x00 } },
		//	{ 0x6F, 1, { 0x6F, 0x00 } },

		/* ISO 8859-1 Character Codes 112..127 */
		//	{ 0x70, 1, { 0x70, 0x00 } },
		//	{ 0x71, 1, { 0x71, 0x00 } },
		//	{ 0x72, 1, { 0x72, 0x00 } },
		//	{ 0x73, 1, { 0x73, 0x00 } },
		//	{ 0x74, 1, { 0x74, 0x00 } },
		//	{ 0x75, 1, { 0x75, 0x00 } },
		//	{ 0x76, 1, { 0x76, 0x00 } },
		//	{ 0x77, 1, { 0x77, 0x00 } },
		//	{ 0x78, 1, { 0x78, 0x00 } },
		//	{ 0x79, 1, { 0x79, 0x00 } },
		//	{ 0x7A, 1, { 0x7A, 0x00 } },
		//	{ 0x7B, 1, { 0x7B, 0x00 } },
		//	{ 0x7C, 1, { 0x7C, 0x00 } },
		//	{ 0x7D, 1, { 0x7D, 0x00 } },
		//	{ 0x7E, 1, { 0x7E, 0x00 } },
		ToXml[0x7F].map = xmlEscape(0x7F);

//		Initialize remaining ASCII7 string maps

		for(idx = 0; idx <= 0x7F; idx ++) {
			if(ToXml[idx].map == null) {
				ca[0] = (char)idx;
				ToXml[idx].map = new String(ca);
			}
		}

//		Initialize remaining 8859-1 string maps

		/*
		 *	ISO 8859-1 Character Codes 128..255
		 *
		 *	It turns out Xerces 2.2.0 doesn't recognize a lot
		 *	of extended characters.  Rather than try to isolate
		 *	which, we'll just use numeric character codes instead.
		 */
		for(idx = 0x80; idx <= 0xFF; idx ++) {
			ToXml[idx].map = xmlEscape(idx);
		}

//		Initialize the mapping lengths

		for(idx = 0; idx <= 0xFF; idx ++) {
			if(ToXml[idx].map == null) {
				throw IAssertionError.getService().getInstance("ToXml map entry " + Integer.toString(idx) + " corrupt!");
			}
			ToXml[idx].len = (byte)ToXml[idx].map.length();
			if(ToXml[idx].len <= 0) {
				throw IAssertionError.getService().getInstance("ToXml map entry " + Integer.toString(idx) + " is empty!");
			}
		}
	}
}

