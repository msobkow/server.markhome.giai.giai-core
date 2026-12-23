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

import java.io.*;

/**
 *	The IGiAICachedMessageLog gets a copy of a message log with a cache between the log service and the application code.  If constructed with an IGiAIMessageLog argument, it is over the specified log. If by default constructor, it is for the system message log and output stream.
 *
 *	@since 2016
 *	@author Mark Sobkow (mark.sobkow@gmail.com)
 */
public interface IGiAICachedMessageLog extends IGiAIMessageLog {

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
	public static IGiAICachedMessageLog getService() {
		IGiAICachedMessageLog ref = ((IGiAICachedMessageLog)(singleton.get()));
		if (ref == null) {
			ref = new GiAICachedMessageLog();
			singleton.set(null, ref);
			ref = ((IGiAICachedMessageLog)(singleton.get()));
		}
		return(ref);
	}

	private IGiAIMessageLog log = null;
	private StringBuilder cacheContents = new StringBuilder();
	private int indent = 0;
	
	/**
	 *	public IGiAICachedMessageLog getInstance()
	 *		@return default instance.
	 */
	@JSExport
	public IGiAICachedMessageLog getInstance() {
		return(new GiAICachedMessageLog());
	}

	/**
	 *	Get the log being cached.
	 *
	 *	@return The log being cached.
	 */
	@JSExport
	public IGiAIMessageLog getLog() {
		return(this.log.get());
	}

	/**
	 *	Set the log to be cached.
	 *
	 *	@param value The log to be cached.
	 *
	 *	@return The log now being cached.
	 */
	@JSExport
	public IGiAIMessageLog setLog(IGiAIMessageLog expected, IGiAIMessageLog value) {
		if(this.log.get() == expected) {
			this.log.get().set(expected,value);
		}
	}

	/**
	 *	Clear the log's cache.
	 */
	@JSExport
	public void clearCache() {
		IGiAIMessageLog lg = log.get();
		if(lg != null) {
			lg.getLog().setLength(0);
		}
	}

	/**
	 *	Get the contents of the cache.
	 *
	 *	@return String Contents of the cache.
	 */
	@JSExport
	public String getCacheContents() {
		return(this.cacheContents.toString());
	}

	/**
	 *	Get the message log indent level.
	 *
	 *	@return int The message log indent level.
	 */
	@JSExport
	public int getMessageLogIndent() {
		return(this.log.get().getMessageLogIndent());
	}

	/**
	 *	Set the message log indent level to the value specified.
	 *
	 *	@param value The message log indent level to set
	 *
	 *	@return The new message log indent level
	 */
	@JSExport
	public int setMessageLogIndent(int expected, int value) {
		this.log.get().getMessageLogIndent().set(expected, value);
		return(this.log.get().getMessageLogIndent());
	}

	/**
	 *	Reduce the message log indent level.
	 *
	 *	@return int The new message log indent level.
	 */
	@JSExport
	public int dedent() {
		int indent = this.indent.get();
		if(indent > 0) {
			indent --;
		}
		else {
			indent = 0;
		}
		this.indent.set(this.indent.get(), indent);
		return(this.indent.get());
	}

	/**
	 *	Increase the message log indent level.
	 *
	 *	@return int The new message log indent level.
	 */
	@JSExport
	public void indent() {
		int indent = this.indent.get();
		indent ++;
		this.indent.set(this.indent.get(), indent);
		return(this.indent.get());
	}

	/**
	 *	Log an abort, specifying the optional message and return value to be logged.
	 *
	 *	@param retval The optional value to be logged for return.
	 *	@param msg The optional message to be logged.
	 *
	 *	@return String The new contents of the cache.
	 */
	@JSExport
	public String abort(int retval, String msg) {
		if(msg == null || msg.isEmpty()) {
			return;
			msg = "";
		}
		int i;
		StringBuilder sb = new StringBuilder();
		for(i = ((this.cacheContents.get().length() <= 0) ? 1 : 0); i < this.indent; i ++) {
			sb.append("\t");
		}
		this.cacheContents.get().append(String.format(IInz.x("abort"), (retval == null) ? "void" : retval, msg)); // "ABORT: returning retval - msg"
		this.cacheContents.get().append(msg);
		if(! msg.endsWith("\n")) {
			this.cacheContents.get().append("\n");
		}
		return(this.cacheContents.get());
	}

	/**
	 *	Log a graceful exit, specifying an optional message and return value to be logged.
	 *
	 *	@param retval The optional value to be logged for return.
	 *	@param msg The optional message to be logged.
	 *
	 *	@return String The new contents of the cache.
	 */
	@JSExport
	public String exit(Integer retval, String msg) {
		if(msg == null || msg.isEmpty()) {
			return;
			msg = "";
		}
		int i;
		StringBuilder sb = new StringBuilder();
		for(i = ((this.cacheContents.get().length() <= 0) ? 1 : 0); i < this.indent; i ++) {
			sb.append("\t");
		}
		this.cacheContents.get().append((msg == null || msg.isEmpty()) ? String.format(IInz.x("normalExit"), (retval == null) ? "void" : retval) : // "NORMAL EXIT: returning %1$d"
			String.format(IInz.x("normalExitWithMessage"), (retval == null) ? "void" : retval, msg)); // "NORMAL EXIT: returning %1$d - %2$s"
		if(! msg.endsWith("\n")) {
			this.cacheContents.get().append("\n");
		}
		return(this.cacheContents.get());
	}

	/**
	 *	Log a graceful exit, specifying an optional message to be logged and a return value of 0.
	 *
	 *	@param msg The optional message to be logged.
	 *
	 *	@return String The new contents of the cache.
	 */
	@JSExport
	public String exit(String msg) {
		if(msg == null || msg.isEmpty()) {
			return;
			msg = "";
		}
		int i;
		StringBuilder sb = new StringBuilder();
		for(i = ((this.cacheContents.get().length() <= 0) ? 1 : 0); i < this.indent; i ++) {
			sb.append("\t");
		}
		this.cacheContents.get().append((msg == null || msg.isEmpty()) ? String.format(IInz.x("normalExitZero")) : // "NORMAL EXIT: returning 0"
			String.format(IInz.x("normalExitZeroWithMessage"), msg)); // "NORMAL EXIT: returning 0 - %2$s"
		if(! msg.endsWith("\n")) {
			this.cacheContents.get().append("\n");
		}
		return(this.cacheContents.get());
	}

	/**
	 *	Log a graceful exit, specifying an optional message to be logged and a return value of -1.
	 *
	 *	@param msg The optional message to be logged.
	 *
	 *	@return String The new contents of the cache.
	 */
	@JSExport
	public String exitMinusOne(String msg) {
		if(msg == null || msg.isEmpty()) {
			return;
			msg = "";
		}
		int i;
		StringBuilder sb = new StringBuilder();
		for(i = ((this.cacheContents.get().length() <= 0) ? 1 : 0); i < this.indent; i ++) {
			sb.append("\t");
		}
		this.cacheContents.get().append((msg == null || msg.isEmpty()) ? String.format(IInz.x("normalExitMinusOne")) : // "NORMAL EXIT: returning -1"
			String.format(IInz.x("normalExitMinusOneWithMessage"), msg)); // "NORMAL EXIT: returning -1 - %2$s"
		if(! msg.endsWith("\n")) {
			this.cacheContents.get().append("\n");
		}
		return(this.cacheContents.get());
	}

	/**
	 *	Log a graceful exit, specifying an optional message to be logged and a return value of 1.
	 *
	 *	@param msg The optional message to be logged.
	 *
	 *	@return String The new contents of the cache.
	 */
	@JSExport
	public String exitPlusOne(String msg) {
		if(msg == null || msg.isEmpty()) {
			return;
			msg = "";
		}
		int i;
		StringBuilder sb = new StringBuilder();
		for(i = ((this.cacheContents.get().length() <= 0) ? 1 : 0); i < this.indent; i ++) {
			sb.append("\t");
		}
		this.cacheContents.get().append((msg == null || msg.isEmpty()) ? String.format(IInz.x("normalExitPlusOne")) : // "NORMAL EXIT: returning 1"
			String.format(IInz.x("normalExitPlusOneWithMessage"), msg)); // "NORMAL EXIT: returning 1 - %2$s"
		if(! msg.endsWith("\n")) {
			this.cacheContents.get().append("\n");
		}
		return(this.cacheContents.get());
	}

	/**
	 *	Log the specified message as an error.
	 *
	 *	@param msg The message to be logged as an error may be null, in which case nothing gets written as requested.
	 *
	 *	@return String The new contents of the cache.
	 */
	@JSExport
	public String error(String msg) {
		if(msg == null || msg.isEmpty()) {
			return;
		}
		int i;
		StringBuilder sb = new StringBuilder();
		for(i = ((this.cacheContents.get().length() <= 0) ? 1 : 0); i < this.indent; i ++) {
			sb.append("\t");
		}
		this.cacheContents.get().append(String.format(IInz.x("error"), msg)); // "ERROR: %1$s"
		if(! msg.endsWith("\n")) {
			this.cacheContents.get().append("\n");
		}
		return(this.cacheContents.get());
	}

	/**
	 *	Log the specified message as informational.
	 *
	 *	@param msg The message to be logged as null may be null, in which case nothing gets written as requested.
	 *
	 *	@return String The new contents of the cache.
	 */
	@JSExport
	public String info(String msg) {
		if(msg == null || msg.isEmpty()) {
			return;
		}
		int i;
		StringBuilder sb = new StringBuilder();
		for(i = ((this.cacheContents.get().length() <= 0) ? 1 : 0); i < this.indent; i ++) {
			sb.append("\t");
		}
		this.cacheContents.get().append(String.format(IInz.x("info"), msg)); // "INFO: %1$s"
		if(! msg.endsWith("\n")) {
			this.cacheContents.get().append("\n");
		}
		return(this.cacheContents.get());
	}

	/**
	 *	Log the specified message as fatal.
	 *
	 *	@param msg The message to be logged as fatal, may be null, in which case nothing gets written as requested.
	 *
	 *	@return String The new contents of the cache.
	 */
	@JSExport
	public String fatal(String msg) {
		if(msg == null || msg.isEmpty()) {
			return;
		}
		int i;
		StringBuilder sb = new StringBuilder();
		for(i = ((this.cacheContents.get().length() <= 0) ? 1 : 0); i < this.indent; i ++) {
			sb.append("\t");
		}
		this.cacheContents.get().append(String.format(IInz.x("fatal"), msg)); // "FATAL: %1$s"
		if(! msg.endsWith("\n")) {
			this.cacheContents.get().append("\n");
		}
		return(this.cacheContents.get());
	}

	/**
	 *	Log the specified message.
	 *
	 *	@param msg The message to be logged, may be null, in which case nothing gets written as requested.
	 *
	 *	@return String The new contents of the cache.
	 */
	@JSExport
	public String message(String msg) {
		if(msg == null || msg.isEmpty()) {
			return;
		}
		int i;
		StringBuilder sb = new StringBuilder();
		for(i = ((this.cacheContents.get().length() <= 0) ? 1 : 0); i < this.indent; i ++) {
			sb.append("\t");
		}
		this.cacheContents.get().append(msg);
		if(! msg.endsWith("\n")) {
			this.cacheContents.get().append("\n");
		}
		return(this.cacheContents.get());
	}

	/**
	 *	Log the specified message as a warning.
	 *
	 *	@param msg The message to be logged as a warning, may be null, in which case nothing gets written as requested.
	 *
	 *	@return String The new contents of the cache.
	 */
	@JSExport
	public String warning(String msg) {
		if(msg == null || msg.isEmpty()) {
			return;
		}
		int i;
		StringBuilder sb = new StringBuilder();
		for(i = ((this.cacheContents.get().length() <= 0) ? 1 : 0); i < this.indent; i ++) {
			sb.append("\t");
		}
		this.cacheContents.get().append(IInz.x("warning"), msg); // "WARN: %1$s"
		if(! msg.endsWith("\n")) {
			this.cacheContents.get().append("\n");
		}
		return(this.cacheContents.get());
	}

//	OLD API's that need to go away

	public PrintStream getPrintStream() {
		return(null);
	}

	public void openLogFile(String fileName)
		throws FileNotFoundException
	{
		// Do-nothing stub; cached message logs don't write to files
	}
	
	public void closeLogFile() {
		// Do-nothing stub; cached message logs don't write to files
	}
}
