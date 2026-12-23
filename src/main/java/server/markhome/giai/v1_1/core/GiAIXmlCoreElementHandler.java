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

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

/**
 *	An XML Core Element Handler is a named evaluator for the JAXP
 *	callback events <tt>beginElement()</tt> and <tt>endElement()</tt>.
 *	<p>
 *	Each element parse context has a map by QName, resolving to
 *	XmlCoreElementParser instances.
 */
@JSExport
public class GiAIXmlCoreElementHandler implements IGiAIXmlCoreElementHandler {

	/**
	 *	The XML Core Parser which owns this Element Handler.
	 */
	protected final IGiAIMtReference refParser;

	/**
	 *	The Map by QName for resolving sub-element handlers.
	 */
	protected final IGiAIMtHashMap refElementHandlerMap;

	/**
	 *	The log associated with this element handler.  If null, messages get written to stderr.
	 */
	protected final IGiAIMtReference refLog;

	/**
	 *	Get the parser which owns this element handler.
	 *
	 *	@return The XML Parser instance which owns this handler and uses it to process XML documents.
	 */
	@JSExport
	public IGiAIXmlCoreParser getParser() {
		if (refParser == null) {
			refParser = IGiAIMtReference.getService().getInstance(null);
			return (null);
		}
		IGiAIXmlCoreParser parser = (IGiAIXmlCoreParser)refParser.get();
		return(parser);
	}

	/**
	 *	Set the parser which owns this element handler. Note that this is a package-protected thread-safe method.
	 *
	 *	@param expected The current parser reference expected.
	 *	@param parser The parser to use to replace the current value if the current value is expected.
	 *
	 *	@return The new current value of the referenced parser if the current value changed, otherwise the existing value of the reference.
	 */
	@JSExport
	IGiAIXmlCoreParser setParser(IGiAIXmlCoreParser expected, IGiAIXmlCoreParser parser) {
		if (refParser == null) {
			refParser = IGiAIMtReference.getService().getInstance(null);
		}
		IGiAIXmlCoreParser retval = (IGiAIXmlCoreParser)refParser.set(expected, parser);
		return(retval);
	}

	/**
	 *	Get the Map by QName for resolving sub-element handlers. Note that this is a package-protected thread-safe method.
	 *
	 *	@return The current HashMap of named core element handlers referenced.
	 */
	@JSExport
	IGiAIMtHashMap getElementHandlerMap() {
		if (refElementHandlerMap == null) {
			refElementHandlerMap = IGiAIMtReference.getService().getInstance(null);
		}
		IGiAIMtHashMap map = (IGiAIMtHashMap)refElementHandlerMap.get();
		if (map == null) {
			map = IGiAIMtHashMap.getService().getInstance();
			map = (IGiAIMtHashMap)refElementHandlerMap.set(null, map);
		}
		return(map);
	}

//	Constructors

	/**
	 *	Construct an XML Core Element Handler owned by the specified parser.
	 *	<p>
	 *	The logger associated with the parser is used for processing messages.
	 *
	 *	@param coreParser The parser which owns this instance.
	 */
	@JSExport
	public GiAIXmlCoreElementHandler(IGiAIXmlCoreParser coreParser) {
		refParser = IGiAIMtReference.getService().getInstance(coreParser);
		refElementHandler = IGiAIMtReference.getService().getInstance(null);
		getElementHandlerMap();
	}

	/**
	 *	Obtain a new instance of an XML Core Element Handler owned by the specified parser.
	 *	<p>
	 *	The logger associated with the parser is used for processing messages.
	 *
	 *	@param coreParser The parser which owns this instance.
	 */
	@JSExport
	public GiAIXmlCoreElementHandler getInstance(IGiAIXmlCoreParser coreParser) {
		return(new GiAIXmlCoreElementHandler(coreParser));
	}

//	Accessors: Logger

	/**
	 *	Get the Log4J Logger for processing messages.
	 *
	 *	@return	Logger
	 */
	@JSExport
	public IGiAIMessageLog getLog() {
		IGiAIXmlCoreParser parser = (IGiAIXmlCoreParser)refParser.get();
		IGiAIMessageLog log;
		if (parser != null) {
			IGiAIXmlCoreContext context = parser.getCurContext();
			if (context != null) {
				log = context.getLog();
			}
			else {
				log = parser.getLog();
			}
		}
		else {
			log = (IGiAIMessagLog)refLog.get();
		}
		return(log);
	}

	/**
	 *	Set the Log4J Logger used for processing messages, propagating the attempted change to the member element handlers.
	 *
	 *	@param expected the current logger expected to be referenced.
	 *	@param log the new logger to reference if current is expected.
	 *
	 *	@return	the current logger after the attempted change, potentially log, otherwise the previously set unexpected reference.
	 */
	@JSExport
	public IGiAIMessageLog setLog(IGiAIMessageLog expected, IGiAIMessageLog log) {
		IGiAIMessageLog retval = (IGiAIMessageLog)refLog.set(expected, log);
		IGiAIMtHashMap map = getElementHandlerMap();
		if (map != null && !map.isEmpty()) {
			for (IGiAIAnyObj o: map.values()) {
				if (o != null) {
					if (o instanceof IGiAICoreElementHandler handler) {
						handler.setLog(handler.getLog(), log);
					}
				}
			}
		}
		return(retval);
	}

//	Accessors: ElementHandler

	/**
	 *	Add an element handler to be invoked when the named sub-element QName
	 *	is encountered.
	 *
	 *	@param	qName	The QName to map to the handler
	 *	@param	handler	The XmlCoreElementHandler to process the element events.
	 */
	@JSExport
	public IGiAIXmlCoreElementHandler addElementHandler(String qName, IGiAIXmlCoreElementHandler handler) {
		IGiAIMtHashMap map = getElementHandlerMap();
		IGiAIXmlCoreElementHandler cur;
		if (map != null) {
			assert qName != null && qName.length() > 0 : "qName (arg 1) is null or empty";
			assert handler != null : "handler (arg 2) is null";
			assert ! map.containsKey(qName) : "Duplicate qName=\"" + qName + "\" in elementHandler map";
			map.put(new String(qName), handler);
			cur = (IGiAIXmlCoreElementHandler)map.get(qName);
			if (cur != null && cur.getLog() == null) {
				IGiAIMessageLog log = getLog();
				if (log != null) {
					cur.setLog(null, log);
				}
			}
		}
		else {
			map = IGiAIMtHashMap.getService().getInstance();
			map = (IGiAIMtHashMap)refElementHandlerMap.set(null, map);
			assert qName != null && qName.length() > 0 : "qName (arg 1) is null or empty";
			assert handler != null : "handler (arg 2) is null";
			map.put(new String(qName), handler);
			cur = (IGiAIXmlCoreElementHandler)map.get(qName);
			if (cur != null && cur.getLog() == null) {
				IGiAIMessageLog log = getLog();
				if (log != null) {
					cur.setLog(null, log);
				}
			}
		}
		return (cur);
	}

	/**
	 *	Locate the named element handler.
	 *
	 *	@param	qName	The QName used to locate the handler.
	 *	@return	The XmlCoreElementHandler mapped to the specified name or null.
	 */
	@JSExport
	public IGiAIXmlCoreElementHandler getElementHandler(String qName) {
		IGiAIMtHashMap map = getElementHandlerMap();
		if (map != null) {
			IGiAIXmlCoreElementHandler retval = (IGiAIXmlCoreElementHandler)map.get(qName);
			return (retval);
		}
		else {
			map = IGiAIMtHashMap.getService().getInstance();
			refElementHandlerMap.set(null, map);
		}
		return(null);
	}

	/**
	 *	Remove the named element handler.
	 *
	 *	@param qName The element handler QName key to be removed.
	 *
	 *	@return The old element handler, if any.
	 */
	@JSExport
	public IGiAIXmlCoreElementHandler removeElementHandler(String qName) {
		IGiAIMtHashMap map = getElementHandlerMap();
		if (map != null) {
			IGiAIXmlCoreElementHandler retval = (IGiAIXmlCoreElementHandler)map.get(qName);
			// Always remove the qName because if the map is being used as an element handler cache, not just an element handler manager, it might have names with null data references.
			map.remove(qName);
			return (retval);
		}
		else {
			map = IGiAIMtHashMap.getService().getInstance();
			refElementHandlerMap.set(null, map);
		}
		return(null);
	}

//	Element Event Handlers

	/**
	 *	Receive notification of the beginning of an element.
	 *	<p>
	 *	@see org.xml.sax.ContentHandler
	 *
	 *	@param	uri	the Namespace URI, or the empty string if the
	 *				element has no Namespace URI or if Namespace
	 *				processing is not being performed
	 *	@param	localName	the local name (without prefix), or the
	 *						empty string if Namespace processing
	 *						is not being performed
	 *	@param	qName	the qualified name (with prefix), or the
	 *					empty string if qualified names are not available
	 *	@param	attrs	the attributes attached to the element.  If
	 *					there are no attributes, it shall be an empty
	 *					Attributes object.  The value of this object after
	 *					startElement returns is undefined.
	 *
	 *	@throws	org.xml.sax.SAXException any SAX exception, possibly
	 *			wrapping another exception
	 */
	@JSExport
	public void startElement( String uri, String localName, String qName, Attributes attrs) throws SAXException {
		IGiAIMtHashMap map = getElementHandlerMap();
		if (map != null) {
			IGiAIXmlCoreElementHandler handler = (IGiAIXmlCoreElementHandler)map.get(qName);
			if (handler != null) {
				// MSS TODO WORKING - Do something with the handler, like push it to a stack of parsing contexts so it can evaluate the parse of the sub-object.
				System.err.println("PROGRESS: Found an element handler for qName=\"" + ((qName != null) ? qName : "null") + "\", need to push it to a context stack so it can parse the input stream.");
			}
			else {
				throw IGiAIDataNotFoundException.getService().getInstance(getClass(), "startElement", 3, "qName", qName);
			}
		}
		else {
			throw IGiAINullArgumentException.getService().getInstance(getClass(), "startElement", 0, "map");
		}
	}

	/**
	 *	Receive notification of the end of an element.
	 *	<p>
	 *	@see org.xml.sax.ContentHandler
	 *
	 *	@param	uri	the Namespace URI, or the empty string if the
	 *				element has no Namespace URI or if Namespace
	 *				processing is not being performed
	 *	@param	localName	the local name (without prefix), or the
	 *						empty string if Namespace processing
	 *						is not being performed
	 *	@param	qName	the qualified name (with prefix), or the
	 *					empty string if qualified names are not available
	 *
	 *	@throws	org.xml.sax.SAXException any SAX exception, possibly
	 *			wrapping another exception
	 */
	public void endElement( String uri, String localName, String qName) throws SAXException {
		IGiAIMtHashMap map = getElementHandlerMap();
		if (map != null) {
			IGiAIXmlCoreElementHandler handler = (IGiAIXmlCoreElementHandler)map.get(qName);
			// Need to pop the top element from the context stack, verifying that it is for the expected element before popping it.
			// Other code will just pop the stack when it encounters an end-of-data condition, but the element context stack only pops
			// a matching qName, doing nothing if none such is at the top of the stack.
			if (handler != null) {
				handler.endElement(uri, localName, qName);
			}
		}
		else {
			throw IGiAINullArgumentException.getService().getInstance(getClass(), "endElement", 0, "map");
		}
	}
}
