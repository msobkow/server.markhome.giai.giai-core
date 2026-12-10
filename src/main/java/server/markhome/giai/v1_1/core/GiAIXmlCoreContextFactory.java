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


/**
 *	An XML Core Context Factory instantiates new instances
 *	derived from XmlCoreContext. 
 */
public class GiAIXmlCoreContextFactory implements IGiAIXmlCoreContextFactory {

	/**
	 *	The Parser which owns this factory.
	 */
	protected final IGiAIMtReference refParser;

	/**
	 *	The Message Log which should receive output from the parse process. If no log is set, the messages are sent to stderr.
	 */
	protected final IGiAIMtReference refLog;

	/**
	 *	Construct a default instance with no referenced log or parser associated with it.
	 */
	@JSExport
	public GiAIXmlCoreContextFactory() {
		refParser = IGiAIMtReference.getService().getInstance(null);
		refLog = IGiAIMtReference.getService().getInstance(null);
	}

	/**
	 *	Construct an instance using the specified message log and XML parser instances.
	 *	If the log is null, the log associated with the parser is used instead of the null argument value.
	 *
	 *	@param log The message log to write information about the parsing process to.
	 *	@param parser The Xml parser that is going to own this factory.
	 */
	@JSExport
	public GiAIXmlCoreContextFactory(IGiAIMessageLog log, IGiAIXmlCoreParser parser) {
		refParser = IGiAIMtReference.getService().getInstance(parser);
		if(log == null) {
			refLog = IGiAIMtReference.getService().getInstance(parser.getLog());
		}
		else {
			refLog = IGiAIMtReference.getService().getInstance(log);
		}
	}

	/**
	 *	Construct an instance using the specified XML parser instance, and wire the parsers log to this instance.
	 *
	 *	@param parser The Xml parser that is going to own this factory.
	 */
	@JSExport
	public GiAIXmlCoreContextFactory(IGiAIXmlCoreParser parser) {
		refParser = IGiAIMtReference.getService().getInstance(parser);
		refLog = IGiAIMtReference.getService().getInstance(parser.getLog());
	}

	/**
	 *	Get the application processing logger.
	 *
	 *	@return	The application processing Log4J Logger.
	 */
	@JSExport
	public IGiAIMessageLog getLog() {
		IGiAIMessageLog log = (IGiAIMessageLog)refLog.get();
		if (log == null) {
			log = new GiAIMessageLog();
			log = (IGiAIMessageLog)refLog.set(null, log);
		}
		return(log);
	}

	/**
	 *	Set the application processing logger.
	 *
	 *	@param expected the value the current log is expected to reference
	 *	@param log the log to associate with this factory for wiring to all contexts it creates.
	 *
	 *	@return	The application processing Log4J Logger.
	 */
	@JSExport
	public IGiAIMessageLog setLog(IGiAIMessageLog expected, IGiAIMessageLog log) {
		IGiAIMessageLog log = (IGiAIMessageLog)refLog.set(expected, log);
		return(log);
	}

	/**
	 *	Get the parser that constructed this context instance.
	 *
	 *	@return	The parser that owns this instance.
	 */
	@JSExport
	public IGiAIXmlCoreParser getParser() {
		IGiAIXmlCoreParser parser = (IGiAIXmlCoreParser)refParser.get();
		return(parser);
	}

	/**
	 *	Set the parser that owns this context instance. Note that this is a package-protected method.
	 *
	 *	@param parser The parser instance which will own this factory after invocation.
	 *
	 *	@return The parser which now owns the factory. May be a different instance if the current value was not expected.
	 */
	@JSExport
	public IGiAIXmlCoreParser setParser(IGiAIXmlCoreParser expected, IGiAIXmlCoreParser parser) {
		IGiAIXmlCoreParser retval = (IGiAIXmlCoreParser)refParser.set(expected, parser);
		if (retval != null && refLog.get() == null) {
			refLog.set(null, retval.getLog());
		}
		return(retval);
	}

	/**
	 *	Copy an XML Core Context.
	 *
	 *	@param	src	The context to copy.  The parser which owns the source context also gets copied; change the attribute later if need be.
	 *	@param	qName	The QName of the element about to be processed.
	 *	@param	handler	The XmlCoreElementHandler which will be used for processing.
	 */
	@JSExport
	public IGiAIXmlCoreContext getCoreContextInstance(IGiAIXmlCoreContext src, String qName, IGiAIXmlCoreElementHandler handler) {
		IGiAIXmlCoreContext context = IGiAIXmlCoreContext.getService().getInstance(src, qName, handler);
		return(context);
	}

	/**
	 *	Construct a "root" XML Core Context instance.
	 *
	 *	@param	coreParser	The parser which owns this instance.
	 *	@param	log	IGiAIMessageLog to use, if null, use parser's logger.
	 *	@param	handler	The XmlCoreElementHandler which will be processing the doc root.
	 */
	@JSExport
	public IGiAIXmlCoreContext getCoreContextInstance(IGiAIXmlCoreParser coreParser, IGiAIMessageLog jLogger, IGiAIXmlCoreElementHandler elementHandler) {
		IGiAIXmlCoreContext root = IGiAIXmlCoreContext.getService().getInstance(coreParser, jLogger, elementHandler);
		return(root);
	}
}
