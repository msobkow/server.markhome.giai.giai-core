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
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;


/**
 *	An OmxParser is an abstract Xerces-J DefaultHandler.
 *
 *	This class defines constants which are used by most SAX2 parser
 *	implementations.
 *
 *	Based on Xerces-J 2.8.0 "ParserAPIUsage.java" sample
 *	code published under Apache License 2.0.
 *
 *	@see	http://xerces.apache.org/
 */
@JSExport
public class GiAIXmlCoreParser extends DefaultHandler implements IGiAIXmlCoreParser, IGiAIXmlCoreContextFactory {

//	Instance Attributes

	/**
	 *	Is XInclude processing enabled?
	 */
	protected IGiAIMtBoolean mtXIncludeAware;

	/**
	 *	Is secure processing enabled?
	 */
	protected IGiAIMtBoolean mtSecureProcessingEnabled;

	/**
	 *	The log reference. Messaging gets routed to System.err if no log has been set.
	 */
	protected IGiAIMtReference refLog;

	/**
	 *	The current document locator of the parse.
	 */
	protected IGiAIMtReference refDocumentLocator;

	/**
	 *	The root element handler for processing schema documents.
	 */
	protected IGiAIMtReference refRootElementHandler;

	/**
	 *	The processing of startDocument, endDocument,
	 *	startElement, and stopElement events maintains
	 *	the processing context stack of the parser.
	 */
	protected IGiAIMtReference refContextStack;

	/**
	 *	The Context factory to use.
	 *	<p>
	 *	If no context factory is ever specified, the default "this"
	 *	factory is used.
	 */
	protected IGiAIMtReference refContextFactory;

	// private static XMLGrammarPoolImpl grammarPool = new XMLGrammarPoolImpl();
	
	// public static XMLGrammarPool getGrammarPool() {
	// 	return(grammarPool);
	// }

	// public static Grammar addToGrammarPool(String name, InputStream input) {
	// 	assert grammarPool != null;
		
	// 	XMLGrammarPreparser preparser = new XMLGrammarPreparser();
	// 	preparser.setGrammarPool(grammarPool);
	// 	preparser.registerPreparser(XMLGrammarDescription.XML_SCHEMA, null);
	// 	Grammar grammar;
    //     XMLInputSource inputSource = new XMLInputSource("parseGrammar", name, name, input, "UTF-8");
    //     try {
    //     	grammar = preparser.preparseGrammar(XMLGrammarDescription.XML_SCHEMA, inputSource);
    //     }
    //     catch(IOException e) {
    //     	grammar = null;
    //     }
    //     try {
    //     	input.close();
    //     }
    //     catch(IOException e) {
    //     }
    //     if(grammar != null) {
    //     	Grammar existingGrammar = grammarPool.retrieveGrammar(grammar.getGrammarDescription());
    //     	if(existingGrammar != null) {
    //     		grammar = existingGrammar;
    //     	}
    //     	else {
    //     		grammarPool.putGrammar(grammar);
    //     	}
    //     }
		
	// 	return(grammar);
	// }

//	Constructors

	/**
	 *	Construct a default instance of null references and default values.
	 */
	@JSExport
	public GiAIXmlCoreParser() {
		mtXIncludeAware = IGiAIMtBoolean.getService().getInstance(DEFAULT_XINCLUDE);
		mtSecureProcessingEnabled = IGiAIMtBoolean.getService().getInstance(DEFAULT_SECURE_PROCESSING);
		refLog = IGiAIMtReference.getService().getInstance(null);
		refDocumentLocator = IGiAIMtReference.getService().getInstance(null);
		refRootElementHandler = IGiAIMtReference.getService().getInstance(null);
		refContextStack = IGiAIMtReference.getService().getInstance(null);
		refContextStack.set(null, new ArrayList<IGiAIXmlCoreContext>());
		refContextFactory = IGiAIMtReference.getService().getInstance(null);
	}

	/**
	 *	Construct an instance using the specified log for output messaging during the parse.
	 */
	@JSExport
	public GiAIXmlCoreParser(IGiAIMessageLog log) {
		mtXIncludeAware = IGiAIMtBoolean.getService().getInstance(DEFAULT_XINCLUDE);
		mtSecureProcessingEnabled = IGiAIMtBoolean.getService().getInstance(DEFAULT_SECURE_PROCESSING);
		refLog = IGiAIMtReference.getService().getInstance(log);
		refDocumentLocator = IGiAIMtReference.getService().getInstance(null);
		refRootElementHandler = IGiAIMtReference.getService().getInstance(null);
		refContextStack = IGiAIMtReference.getService().getInstance(null);
		refContextStack.set(null, new ArrayList<IGiAIXmlCoreContext>());
		refContextFactory = IGiAIMtReference.getService().getInstance(null);
	}

	/**
	 *	Construct a default parser.
	 */
	@JSExport
	public IGiAIXmlCoreParser getInstance() {
		return (new GiAIXmlCoreParser());
	}

	/**
	 *	Construct a default XmlCoreParser logging to the
	 *	specified Log4J log.
	 *
	 *	@param	jlog - Log4J log
	 */
	@JSExport
	public IGiAIXmlCoreParser getInstance(IGiAIMessageLog jlog) {
		return (new GiAIXmlCoreParser(jlog));
	}

//	Accessors: API

	/**
	 *	Get the API implemented.
	 */
	@JSExport
	public String getAPI() {
		throw IGiAIMustOverrideException(getClass(), "getAPI");
	}

//	Accessors: XIncludeAware

	/**
	 *	Is XInclude processing enabled?
	 *
	 *	@return	True if XInclude processing is enabled. 
	 */
	@JSExport
	public boolean isXIncludeAware() {
		return (mtXIncludeAware.get());
	}
	
	/**
	 *	Specify whether to enable or disable XInclude processing.
	 *
	 *	@param	flag - True to enable, false to disable
	 *
	 *	@return The current value of the flag.
	 */
	@JSExport
	public boolean setXIncludeAware(boolean expected, boolean flag) {
		return (mtXIncludeAware.set(expected, flag));
	}

//	Accessors: SecureProcessingEnabled

	/**
	 *	Is secure processing enabled?
	 *
	 *	@return	True if secure processing is enabled. 
	 */
	@JSExport
	public boolean isSecureProcessingEnabled() {
		return (mtSecureProcessingEnabled.get());
	}
	
	/**
	 *	Specify whether to enable or disable secure processing.
	 *
	 *	@param	flag - True to enable, false to disable
	 */
	@JSExport
	public boolean setSecureProcessingEnabled(boolean expected, boolean flag) {
		return (mtSecureProcessingEnabled.set(expected, flag));
	}

//	Accessors: log

	/**
	 *	Get the Log4J log to receive this parser's messages.
	 *
	 *	@return	The Log4J log 
	 */
	@JSExport
	public IGiAIMessageLog getLog() {
		return((IGiAIMessageLog)refLog.get());
	}
	
	/**
	 *	Set the Log4J log to receive this parser's messages.
	 *
	 *	@param	jlog - The log to use
	 */
	@JSExport
	public IGiAIMessageLog setLog(IGiAIMessageLog expected, IGiAIMessageLog jlog) {
		return ((IGiAIMessageLog)refLog.set(expected, jlog));
	}

//	Accessors: RootElementHandler
	
	/**
	 *	Get the element handler for processing the document root.
	 *
	 *	@return	The root element handler
	 */
	@JSExport
	public IGiAIXmlCoreElementHandler getRootElementHandler() {
		return ((IGiAIXmlCoreElementHandler)refRootElementHandler.get());
	}
	
	/**
	 *	Set the element handler for processing the document root.
	 *
	 *	@param	handler	The root element handler to use.
	 */
	@JSExport
	protected IGiAIXmlCoreElementHandler setRootElementHandler(IGiAIXmlCoreElementHandler expected, IGiAIXmlCoreElementHandler handler) {
		return ((IGiAIXmlCoreElementHandler)refRootElementHander.set(expected, handler));
	}

//	Accessors: DocLocator

	/**
	 *	Get the current document locator.
	 *	<p>
	 *	Note that the document locator is only valid during SAX event
	 *	processing.
	 *
	 *	@return	The current document locator if any.
	 */
	@JSExport
	public Locator getDocumentLocator() {
		return((Locator)refDocumentLocator.get());
	}

	/**
	 *	Get a String containing the location info, if there is a locator associated with this parser.
	 *
	 *	@return Either the file location string or an empty string, but never null.
	 */
	@JSExport
	public String getLocationInfo() {
		Locator locator = getDocumentLocator();
		StringBuffer buff = new StringBuffer();
		if(locator != null) {
			String shortName = null;
			String docName = locator.getSystemId();
			if(docName != null) {
				int lastSlash = docName.lastIndexOf('/');
				if((lastSlash >= 0) && (lastSlash != docName.length())) {
					shortName = new String(docName.substring(lastSlash + 1));
				}
			}
			
			if(shortName == null) {
				docName = locator.getPublicId();
				if(docName != null) {
					int lastSlash = docName.lastIndexOf('/');
					if((lastSlash >= 0) && (lastSlash != docName.length())) {
						shortName = new String(docName.substring(lastSlash + 1));
					}
				}
			}
			
			if(shortName != null) {
				buff.append(shortName);
			}
			
			int line = locator.getLineNumber();
			if(line >= 0) {
				buff.append("[" + line);
				int col = locator.getColumnNumber();
				if(col >= 0) {
					buff.append("," + col);
				}
				buff.append("]");
			}
			buff.append(" ");
		}
		return(buff.toString());
	}

//	Accessors: CurContext

	/**
	 *	Get the top element handler on the stack, used to locate the
	 *	handler for a sub-element.
	 *
	 *	@return	The top element handler on the stack.
	 */
	@JSExport
	@Override
	public IGiAIXmlCoreContext getCurContext() {
		ArrayList<IGiAIXmlCoreContext> stack = (ArrayList<IGiAIXmlCoreContext>)refContextStack.get();
		if (stack == null ) {
			stack = (ArrayList<IGiAIXmlCoreContext>)refContextStack.set(null, new ArrayList<IGiAIXmlCoreContext>());
		}
		if(stack.isEmpty()) {
			return(null);
		}
	
		IGiAIXmlCoreContext curContext = stack.getLast();
		return(curContext);
	}

//	Accessors: XmlCoreContextFactory
	
	/**
	 *	Get the context factory to use.
	 *
	 *	@return	The context factory to use.
	 */
	@JSExport
	@Override
	public IGiAIXmlCoreContextFactory getXmlCoreContextFactory() {
		IGiAIXmlCoreContextFactory factory = (IGiAIXmlCoreContextFactory)refContextFactory.get();
		return(factory);
	}

	/**
	 *	Set the context factory to use.
	 *
	 *	@param	factory	The context factory to use.	
	 */
	@JSExport
	@Override
	public IGiAIXmlCoreContextFactory setXmlCoreContextFactory(IGiAIXmlCoreContextFactory expected, GiAIXmlCoreContextFactory factory) {
		IGiAIXmlCoreContextFactory retval = (IGiAIXmlCoreContextFactory)refContextFactory.set(expected, factory);
		return (retval);
	}

//	XmlCoreContextFactory Interface

	/**
	 *	Copy an XML Core Context.
	 *
	 *	@param	src	The context to copy.
	 *	@param	qName	The QName of the element about to be processed.
	 *	@param	handler	The XmlCoreElementHandler which will be used for processing.
	 */
	@JSExport
	@Override
	public IGiAIXmlCoreContext getInstance( IGiAIXmlCoreContext src, String qName, IGiAIXmlCoreElementHandler handler) {
		IGiAIXmlCoreContext retval;
		IGiAIXmlCoreContextFactory factory = (IGiAIXmlCoreContextFactory)refContextFactory.get();
		if((factory != null) && (factory != this)) {
			retval = factory.getInstance(src, qName, handler);
		}
		else {
			retval = new GiAIXmlCoreContext(src, qName, handler);
		}
		return(retval);
	}

	/**
	 *	Construct a "root" XML Core Context instance.
	 *
	 *	@param	coreParser	The parser which owns this instance.
	 *	@param	jlog	Log4J log to use, if null, use parser's log.
	 *	@param	handler	The XmlCoreElementHandler which will be processing the doc root.
	 */
	@JSExport
	public IGiAIXmlCoreContext getInstance(IGiAIXmlCoreParser coreParser, IGiAIMessageLog jlog, IGiAIXmlCoreElementHandler elementHandler) {
		IGiAIXmlCoreContext retval;
		IGiAIXmlCoreContextFactory factory = (IGiAIXmlCoreContextFactory)refContextFactory.get();
		if((factory != null) && (factory != this)) {
			retval = factory.getInstance(coreParser, jlog, elementHandler);
		}
		else {
			retval = new GiAIXmlCoreContext(coreParser, jlog, elementHandler);
		}
		return(retval);
	}

//	ErrorHandler Interface

	/**
	 *	Handle a warning.
	 */
	@JSExport
	public void warning(SAXParseException ex)
		throws SAXException
	{
		String fmt = formatMessage(ex);
		if(log != null) {
			log.message("WARN:  " + fmt);
		}
		else {
			System.err.append("WARN:  " + fmt + "\n");
		}
	}

	/**
	 *	Handle an error.
	 */
	@JSExport
	public void error(SAXParseException ex)
		throws SAXException
	{
		String fmt = formatMessage(ex);
		if(log != null) {
			log.message("ERROR: " + fmt);
		}
		else {
			System.err.append("ERROR: " + fmt + "\n");
		}
	}

	/**
	 *	Handle a fatal error.
	 */
	@JSExport
	public void fatalError(SAXParseException ex)
		throws SAXException
	{
		String fmt = formatMessage(ex);
		if(log != null) {
			log.message("FATAL: " + fmt);
		}
		else {
			System.err.append("FATAL: " + fmt + "\n");
		}
	}

	/**
	 *	Format the error stack for the specified exception.
	 *
	 *	@param	ex - SAXParseException to report.
	 *
	 *	@return	The formatted error stack.
	 */
	@JSExport
	protected String formatMessage(SAXParseException ex) {
		StringBuffer buff = new StringBuffer();

		String systemId = ex.getSystemId();
        if (systemId != null) {
            int index = systemId.lastIndexOf('/');
            if (index != -1) {
                systemId = systemId.substring(index + 1);
            }
            buff.append(systemId);
        }

        buff.append('[');
        buff.append(ex.getLineNumber());
        buff.append(',');
        buff.append(ex.getColumnNumber());
        buff.append("]: ");
        buff.append(ex.getMessage());
        buff.append('\n');

        return(buff.toString());
    }

//	ContentHandler Interface

    /**
     *	Receive an object for locating the origin of SAX document events.
     *	<p>
     *	@see org.xml.sax.ContentHandler
     *
     *	@param	locator an object that can return the location of
     *			any SAX document event
     */
	@JSExport
    public void setDocumentLocator(Locator locator) {
    	super.setDocumentLocator(locator);
    	assert locator != null : "locator (arg 1) is null";
    	documentLocator = locator;
    }

    /**
     *	If there is a document locator, use it's information to
     *	prepare a string of the form "near $SystemId$[<$ineNo$.$ColNo$]",
     *	or at least as much of it as possible.
     *
     *	@return	Formatted string or empty string if there is no locator set.
     */
	@JSExport
	public String getFormattedNearLocation() {
		String retval;
		Locator loc = getDocumentLocator();
		if(loc != null) {
			String sysid = loc.getSystemId();
			if(sysid == null) {
				sysid = "";
			}
			int lineno = loc.getLineNumber();
			int colno = loc.getColumnNumber();
			retval = "near "
				+ sysid
				+ ((lineno > 0)
					? "[" + Integer.toString(lineno)
							+ ((colno > 0)
									? "." + Integer.toString(colno)
									: "")
							+ "]"
					: "")
				+ " ";
		}
		else {
			retval = "";
		}
		return(retval);
	}


    /**
     *	Receive notification of the beginning of an element.
     *	<p>
     *	@see org.xml.sax.ContentHandler
     *	<p>
     *	The base implementation maintains the stack of StringBuffers
     *	used to collect the fragments of elementText.
     *
     *	@param	uri	the Namespace URI, or the empty string if the
     *				element has no Namespace URI or if Namespace
     *				processing is not being performed
     *	@param	localName	the local name (without prefix), or the
     *						empty string if Namespace processing
     *						is not being performed
     *	@param	qName	the qualified name (with prefix), or the
     *        			empty string if qualified names are not available
     *	@param	attrs	the attributes attached to the element.  If
     *					there are no attributes, it shall be an empty
     *					Attributes object.  The value of this object after
     *					startElement returns is undefined.
     *
     *	@throws	org.xml.sax.SAXException any SAX exception, possibly
     *			wrapping another exception
     */
	@JSExport
    public final void startElement(
    	String		uri,
    	String		localName,
		String		qName,
		Attributes	attrs)
	throws SAXException
	{
    	GiAIXmlCoreContext curContext;
    	if(contextStack.isEmpty()) {
    		GiAIXmlCoreElementHandler rootHandler = getRootElementHandler();
    		assert rootHandler != null;
    		GiAIXmlCoreContext rootContext = new GiAIXmlCoreContext(this, getLog(), rootHandler);
    		contextStack.addLast(rootContext);
    	}

		GiAIXmlCoreContext prev = (GiAIXmlCoreContext)contextStack.getLast();
		if(prev == null) {
			throw IRuntimeException.getService().getInstance("ContextStack.top is a null value");
		}

		GiAIXmlCoreElementHandler prevHandler = prev.getElementHandler();
		if(prevHandler == null) {
			throw IRuntimeException.getService().getInstance("ContextStack.top.ElementHandler is null");
		}

		GiAIXmlCoreElementHandler curHandler = prevHandler.getElementHandler(qName);
		if(curHandler == null) {
			throw IRuntimeException.getService().getInstance("ContextStack.top.ElementHandler<"
				+ prevHandler.getClass().getSimpleName() + ">.getElementHandler(\""
				+ qName + "\") has no such mapping");
		}

    	curContext = new GiAIXmlCoreContext(prev, qName, curHandler);

    	contextStack.addLast(curContext);

    	curHandler.startElement(uri, localName, qName, attrs);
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
     *        			empty string if qualified names are not available
     *
     *	@throws	org.xml.sax.SAXException any SAX exception, possibly
     *			wrapping another exception
     */
	@JSExport
    public final void endElement(
    	String	uri,
    	String	localName,
    	String	qName)
	throws SAXException
	{
    	assert ! contextStack.isEmpty() : "ContextStack underflow";

    	GiAIXmlCoreContext curContext = (GiAIXmlCoreContext)contextStack.getLast();
    	GiAIXmlCoreElementHandler curHandler = curContext.getElementHandler();

    	try {
    		curHandler.endElement(uri, localName, qName);
    	}
    	finally {
    		contextStack.removeLast();
    	}
	}

    
    /**
     *	Receive notification of character data.
     *	<p>
     *	@see org.xml.sax.ContentHandler
     *	<p>
     *	Appends the additional characters to the current ElementText
     *	StringBuffer.
     *
     *	@param	ch	the characters from the XML document
     *	@param	start	the start position in the array
     *	@param	length	the number of characters to read from the array
     *
     *	@throws	org.xml.sax.SAXException any SAX exception, possibly
     *			wrapping another exception
     */
	@JSExport
    public final void characters(char ch[], int start, int length)
	throws SAXException
	{
    	if((ch == null) || (length <= 0)) {
    		return;
    	}

    	getCurContext().appendElementText(ch, start, length);
	}

//	Protected Methods

    /**
     *	Append the document locator information to the specified StringBuffer.
     *
     *	@param	buff - The StringBuffer to receive document locator information.
     *
     *	@return	The specified buffer to enable functional chaining.
     */
	@JSExport
    public StringBuffer appendLocatorInformation(StringBuffer buff) {

    	assert buff != null: "buff (arg 1) is null";
    	
    	Locator locator = getDocumentLocator();
    	if(locator != null) {

    		String shortName = null;
    		String docName = locator.getSystemId();
    		if(docName != null) {
    			int lastSlash = docName.lastIndexOf('/');
    			if((lastSlash >= 0) && (lastSlash != docName.length())) {
    				shortName = new String(docName.substring(lastSlash + 1));
    			}
    		}
    		
    		if(shortName == null) {
    			docName = locator.getPublicId();
    			if(docName != null) {
	    			int lastSlash = docName.lastIndexOf('/');
	    			if((lastSlash >= 0) && (lastSlash != docName.length())) {
	    				shortName = new String(docName.substring(lastSlash + 1));
	    			}
    			}
    		}
    		
    		if(shortName != null) {
				buff.append(shortName);
    		}
    		
    		int line = locator.getLineNumber();
    		if(line >= 0) {
    			buff.append("[" + line);
//    			int col = locator.getColumnNumber();
//    			if(col >= 0) {
//    				buff.append("," + col);
//    			}
    			buff.append("]");
    		}
    	}
    	
    	return(buff);
	}

	/**
	 *	Initialize the parser schema.
	 *	<p>
	 *	Load the XSDs for documents accepted by the parser.
	 */
	@JSExport
	protected void initParser() {

		assert log != null : "log must be set before initializaton";
		assert rootElementHandler != null : "RootElementHandler must be set before initialization";

    }

//
//	/**
//	 *	Parse the specified URI
//	 *
//	 *	@param	uri - The URI for the document to parse.
//	 */
//	public abstract void parse(String uri);
//
//	/**
//	 *	Parse the specified Stream
//	 *
//	 *	@param	input - The InputStream for the document to parse.
//	 */
//	public abstract void parse(InputStream inputStream);

}
