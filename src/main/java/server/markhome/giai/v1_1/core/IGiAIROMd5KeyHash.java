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

import java.io.Serializable;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 *	IGiAIROMd5KeyHash implements key hash using an MD5 algorithm that should be treated as read-only; the setters are only for use by JPA internals.
 *
 *	@since 2026
 *	@author Mark Sobkow (mark.sobkow@gmail.com)
 */
@JSObject
public interface IGiAIROMd5KeyHash extends IGiAIKeyHashBase {

	/**
	 *	The hash algorithm used by keys of this type to encode the randomized data bytes in the Base implementation.
	 */
	public final static String HASH_ALGO = "MD5";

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
	public static IGiAIROMd5KeyHash getService() {
		IGiAIROMd5KeyHash ref = ((IGiAIROMd5KeyHash)(singleton.get()));
		if (ref == null) {
			ref = new GiAIROMd5KeyHash();
			ref = ((IGiAIROMd5KeyHash)(singleton.set(null, ref)));
		}
		return(ref);
	}

	/**
	 *	IGiAIROMd5KeyHash getInstance()
	 *		Get an instance that provides the service method implementations.
	 *
	 *	@return IGiAIROMd5KeyHash The instance implementation.
	 */
	@JSExport
	public IGiAIROMd5KeyHash getInstance() {
		return(new GiAIROMd5KeyHash());
	}

	/**
	 *	IGiAIROMd5KeyHash getInstance(i)
	 *		Get an instance that provides the service method implementations with a generated value.
	 *
	 *	@param Dummy integer parameter to indicate a key value should be generated.
	 *
	 *	@return IGiAIROMd5KeyHash The instance implementation with a generated value.
	 */
	@JSExport
	public IGiAIROMd5KeyHash getInstance(int i) {
		return(new GiAIROMd5KeyHash(i));
	}

	/**
	 *	IGiAIROMd5KeyHash getInstance(s)
	 *		Get an instance that provides the service method implementations with a generated value.
	 *
	 *	@param s The string of hexadecimal characters, no more than getHashLengthString() characters long.
	 *
	 *	@return An instance which may be a null if the string s is null.
	 */
	@JSExport
	public IGiAIROMd5KeyHash getInstance(String s) {
		return(new GiAIROMd5KeyHash(s));
	}

	/**
	 *	IGiAIROMd5KeyHash getInstance(a)
	 *		Get an instance using the specified byte array as an initializer for the hash data.
	 *
	 *	@param a The byte array to use to initialize the hash data.
	 *
	 *	@return An instance which may be a null if the byte array a is null.
	 */
	@JSExport
	public IGiAIROMd5KeyHash getInstance(byte[] a) {
		return(new GiAIROMd5KeyHash(a));
	}

	/**
	 *	IGiAIROMd5KeyHash getInstance(k)
	 *		Get an instance using the specified key as an initializer for the hash data.
	 *
	 *	@param k The key to use to initialize the hash data.
	 *
	 *	@return An instance which may be a null if the key k is null.
	 */
	@JSExport
	public IGiAIROMd5KeyHash getInstance(IGiAIROMd5KeyHash k) {
		return(new GiAIROMd5KeyHash(k));
	}

	/**
	 *	IGiAIROMd5KeyHash fromInt(i)
	 *		Get an instance that uses the integer i to initialize the first 4 bytes of the key data.
	 *
	 *	@return IGiAIROMd5KeyHash An instance that uses the integer i to initialize the first 4 bytes of the key data.
	 */
	@JSExport
	public IGiAIROMd5KeyHash fromInt(int i) {
		return(new GiAIROMd5KeyHash(i));
	}

	/**
	 *	IGiAIROMd5KeyHash nullGet()
	 *		Get a null instance.
	 *
	 *	@return IGiAIROMd5KeyHash A null instance
	 */
	@JSExport
	public IGiAIROMd5KeyHash nullGet() {
		return(new GiAIROMd5KeyHash());
	}

	/**
	 *	String nullString()
	 *		Get a null value string.
	 *
	 *	@return String The null value string.
	 */
	@JSExport
	public String nullString() {
		return(NULL_STRING);
	}

	/**
	 *	int getHashLength()
	 *		Get the length of the hash value.
	 *
	 *	@return The length of hashed values (size of the byte arrays.)
	 */
	@JSExport
  	public int getHashLength() {
		return(HASH_LENGTH);
	}

	/**
	 *	int getHashLengthString()
	 *		Get the length of the hash value string form.
	 *
	 *	@return The length of hashed value strings.
	 */
	@JSExport
  	public int getHashLengthString() {
		return(HASH_LENGTH_STRING);
	}

	/**
	 *	String getHashAlgo()
	 *		Get the name of the hash algorithm used.
	 *
	 *	@return The name of the hash algorithm used.
	 */
	@JSExport
  	public String getHashAlgo() {
		return(HASH_ALGO);
	}

	/**
	 *	int compare()
	 *		Compare two instances.
	 *
	 *	@return less than zero if A is less than B, greater than zero if A is greater than B, otherwise zero.
	 */
	@JSExport
  	public int compare(IGiAIROMd5KeyHash a, IGiAIROMd5KeyHash b) {
		if(a != null) {
			if(b != null) {
				return(a.compare(b));
			}
			else {
				return(1);
			}
		}
		else {
			if(b != null) {
				return(-1);
			}
			else {
				return(0);
			}
		}
	}

	/**
	 *	int compare(b)
	 *		Compare an instance.
	 *
	 *	@return less than zero if this is less than B, greater than zero if this is greater than B, otherwise zero.
	 */
	@JSExport
  	public int compare(IGiAIROMd5KeyHash b) {
		if(b != null) {
			return(Arrays.compare(a.getBytes(), b.getBytes()));
		}
		else {
			return(1);
		}
	}

	/**
	 *	int compareOrdered()
	 *		Compare two instances.
	 *
	 *	@return less than zero if A is less than B, greater than zero if A is greater than B, otherwise zero.
	 */
	@JSExport
  	public int compareOrdered(IGiAIROMd5KeyHash a, IGiAIROMd5KeyHash b) {
		if(a != null) {
			if(b != null) {
				return(a.compareOrdered(b));
			}
			else {
				return(1);
			}
		}
		else {
			if(b != null) {
				return(-1);
			}
			else {
				return(0);
			}
		}
	}

	/**
	 *	int compareOrdered()
	 *		Compare two instances.
	 *
	 *	@return less than zero if this is less than B, greater than zero if this is greater than B, otherwise zero.
	 */
	@JSExport
  	public int compareOrdered(IGiAIROMd5KeyHash b);

	/**
	 *	void initStatics()
	 *		Initialize the statics.
	 */
	@JSExport
  	public void initStatics();

	/**
	 *	byte[] sbytesFromHex(s)
	 *		Calculate a hash byte array from a hexadecimal string.
	 *
	 *	@param s The string of hexadecimal characters, no more than getHashLengthString() characters long.
	 *
	 *	@return A byte array or null if the string s is null.
	 */
	@JSExport
  	public byte[] sbytesFromHex(String s);

	/**
	 *	IGiAIROMd5KeyHash fromHex(s)
	 *		Create an instance from a hexadecimal string.
	 *
	 *	@param s The string of hexadecimal characters, no more than getHashLengthString() characters long.
	 *
	 *	@return An instance or null.
	 */
	@JSExport
  	public IGiAIROMd5KeyHash fromHex(String s);

	/**
	 *	Comparator<IGiAIROMd5KeyHash> getComparator()
	 *		Get a Comparator instance for the keys.
	 *
	 *	@return A Comparator for the key instances.
	 */
	@JSExport
	public Comparator<IGiAIROMd5KeyHash> getComparator();

	/**
	 *	byte[] getBytes(k)
	 *		Get the byte array for key value k.
	 *
	 *	@param k The key value to be evaluated.
	 *
	 *	@return The byte array for key value k, or null if k is null.
	 */
	@JSExport
	public static byte[] getBytes(IGiAIROMd5KeyHash k) {
		if(k != null) {
			return(k.getBytes());
		}
		else {
			return(null);
		}
	}

	/**
	 *	byte[] getBytes()
	 *		Get the byte array for this key.
	 *
	 *	@return The byte array for this key.
	 */
	@JSExport
	public byte[] getBytes();

	/**
	 *	boolean isNull(k)
	 *		Is the key k null valued?
	 *
	 *	@return True if k is null or null valued, otherwise false.
	 */
	@JSExport
  	public static boolean isNull(IGiAIROMd5KeyHash k) {
		if(k != null) {
			return(k.isNull());
		}
		else {
			return(true);
		}
	}

	/**
	 *	boolean isNull()
	 *		Is this key null valued?
	 *
	 *	@return True if this key is null valued, otherwise false.
	 */
	@JSExport
  	public boolean isNull();

	/**
	 *	IGiAIROMd5KeyHash hash(s)
	 *		Create an instance by hashing the string s.
	 *
	 *	@param s The string to be hashed.
	 *
	 *	@return An instance or null if s is null.
	 */
	@JSExport
  	public static IGiAIROMd5KeyHash hash(String s);

	/**
	 *	IGiAIROMd5KeyHash hash(a)
	 *		Create an instance by hashing the byte array a.
	 *
	 *	@param a The byte array to be hashed.
	 *
	 *	@return An instance or null if a is null.
	 */
	@JSExport
  	public static IGiAIROMd5KeyHash hash(byte[] a);

	/**
	 *	IGiAIROMd5KeyHash hash(a...)
	 *		Create an instance by hashing the byte arrays a and ....
	 *
	 *	@param a... The byte arrays to be hashed.
	 *
	 *	@return An instance or null if a is null and no other arrays are specified.
	 */
	@JSExport
  	public static IGiAIROMd5KeyHash hash(byte[]... a);

	/**
	 *	IGiAIROMd5KeyHash hash(k...)
	 *		Create an instance by hashing the keys k and ....
	 *
	 *	@param k... The keys to be hashed.
	 *
	 *	@return An instance or null if k is null and no other keys are specified.
	 */
	@JSExport
  	public static IGiAIROMd5KeyHash hash(IGiAIROMd5KeyHash... k);

	/**
	 *	IGiAIROMd5KeyHash hash(i...)
	 *		Create an instance by hashing the integers i and ....
	 *
	 *	@param k... The integers to be hashed.
	 *
	 *	@return An instance.
	 */
	@JSExport
  	public static IGiAIROMd5KeyHash hash(int... k);

	/**
	 *	IGiAIROMd5KeyHash hash(a...)
	 *		Create an instance by hashing the integer arrays a and ....
	 *
	 *	@param a... The integer arrays to be hashed.
	 *
	 *	@return An instance, or null if a is null and no other arrays are specified.
	 */
	@JSExport
  	public static IGiAIROMd5KeyHash hash(int[]... a);

	/**
	 *	IGiAIROMd5KeyHash deepClone(k)
	 *		Create an instance by deep cloning the key data for k.
	 *
	 *	@param k The key value to clone.
	 *
	 *	@return An instance, or null if k is null.
	 */
	@JSExport
  	public static IGiAIROMd5KeyHash deepClone(IGiAIROMd5KeyHash k) {
		return(new GiAIROMd5KeyHash(k));
	}

	/**
	 *	IGiAIROMd5KeyHash deepClone()
	 *		Create an instance by deep cloning this key's data.
	 *
	 *	@return An instance cloned from this one.
	 */
	@JSExport
  	public IGiAIROMd5KeyHash deepClone();

	/**
	 *	IGiAIROMd5KeyHash fromHexQuick(s)
	 *		Create an instance by converting String s from hexadecimal.
	 *
	 *	@param s The hexadecimal string to convert.
	 *
	 *	@return An instance, or null if s is null.
	 */
	@JSExport
  	public static IGiAIROMd5KeyHash fromHexQuick(String s) {
		return(new GiAIROMd5KeyHash(s));
	}

	/**
	 *	IGiAIROMd5KeyHash[] toKeyHashes(a)
	 *		Create an array of instances from an array of hexadecimal strings.
	 *
	 *	@param a The array of hexadecimal strings to convert.
	 *
	 *	@return An array of instances, or null if a was null.
	 */
	@JSExport
  	public static IGiAIROMd5KeyHash[] toKeyHashes(String[] a) {
		if(a == null) {
			return(null);
		}
		GiAIROMd5KeyHash[] arr = new IGiAIROMd5KeyHash[a.length()];
		int i = 0;
		for(String s: a) {
			if(s != null) {
				arr[i++] = new GiAIROMd5KeyHash(s);
			}
			else {
				arr[i++] = null;
			}
		}
		return(arr);
	}

	/**
	 *	List<IGiAIROMd5KeyHash> toKeyHashesList(a)
	 *		Create a list of instances from an array of hexadecimal strings.
	 *
	 *	@param a The array of hexadecimal strings to convert.
	 *
	 *	@return A list of instances, or null if a was null.
	 */
	@JSExport
  	public static List<IGiAIROMd5KeyHash> toKeyHashesList(String[] a) {
		if(a == null) {
			return(null);
		}
		ArrayList<IGiAIROMd5KeyHash> arr = new ArrayList<>(a.length());
		int i = 0;
		for(String s: a) {
			if(s != null) {
				arr.add(new GiAIROMd5KeyHash(s));
			}
			else {
				arr.add(null);
			}
		}
		return(arr);
	}

	/**
	 *	Set<IGiAIROMd5KeyHash> toKeyHashesSet(a)
	 *		Create a set of instances from an array of hexadecimal strings.
	 *
	 *	@param a The array of hexadecimal strings to convert.
	 *
	 *	@return A set of instances, or null if a was null.
	 */
	@JSExport
  	public static Set<IGiAIROMd5KeyHash> toKeyHashesSet(String[] a) {
		if(a == null) {
			return(null);
		}
		HashSet<IGiAIROMd5KeyHash> set = new HashSet<>(a.length());
		int i = 0;
		for(String s: a) {
			if(s != null) {
				set.add(new GiAIROMd5KeyHash(s));
			}
			else {
				if(!set.contains(null)) {
					set.add(null);
				}
			}
		}
		return(set);
	}

	/**
	 *	Think of the following JPA setter as being a protected method that only subclasses of read only objects should ever access, and the "friend" JPA implementation classes. The general public should forget it exists until told otherwise in the modifiable subclass that provides appropriate multi-threaded setters.
	 *
	 *	Set the byte array for key value k to a copy of the byte array a starting at the offset o for the length l. If a is null, set the key data to zeroes.  We want the KeyHash to be immutable so this method shouldn't even exist, but it is necessary for JPA. This is the only code that should use this method.
	 *
	 *	@param k The key value to be updated.
	 *	@param a The byte array to use for the update.  If it is null, then k's key data is set to zeroes.
	 */
	@JSExport
	public static void setBytes(IGiAIROMd5KeyHash k, byte[] a) {
		if(k != null) {
			k.setBytes(a);
		}
		else {
			throw IGiAINullArgumentException.getInstance(GiAIROMd5KeyHash.class, "setBytes", 1, "k");
		}
	}

	/**
	 *	Think of the following JPA setter as being a protected method that only subclasses of read only objects should ever access, and the "friend" JPA implementation classes. The general public should forget it exists until told otherwise in the modifiable subclass that provides appropriate multi-threaded setters.
	 *
	 *	Set the byte array for the key to a copy of the byte array a. This method should only be invoked by JPA, if ever. Pretend you never saw it.
	 *
	 *	@param a The byte array to use for the update.  If it is null, then the key data is set to zeroes.
	 */
	@JSExport
	public void setBytes(byte[] a);

	/**
	 *	Think of the following JPA setter as being a protected method that only subclasses of read only objects should ever access, and the "friend" JPA implementation classes. The general public should forget it exists until told otherwise in the modifiable subclass that provides appropriate multi-threaded setters.
	 *
	 *	Set the byte array for key value k to a copy of the byte array a starting at the offset o for the length l. If a is null, set k's key data to zeroes.  We want the KeyHash to be immutable so this method shouldn't even exist, but it is necessary for JPA. This is the only code that should use this method.
	 *
	 *	@param k The key value to be updated.
	 *	@param a The byte array to use for the update.  If it is null, then k's key data is set to zeroes.
	 *	@param o The offset into the array a
	 *	@param l The number of bytes to copy from array a
	 */
	@JSExport
	public static void setBytes(IGiAIROMd5KeyHash k, byte[] a, int o, int l) {
		if(k != null) {
			if(o < 0) {
				throw IGiAIArgumentUnderflowException.getInstance(GiAIROMd5KeyHash.class, "setBytes", 2, "o", o, 0);
			}
			if(l < 0) {
				throw IGiAIArgumentUnderflowException.getInstance(GiAIROMd5KeyHash.class, "setBytes", 3, "l", l, 0);
			}
			k.setBytes(a, o, l);
		}
		else {
			throw IGiAINullArgumentException.getInstance(GiAIROMd5KeyHash.class, "setBytes", 1, "k");
		}
	}

	/**
	 *	Think of the following JPA setter as being a protected method that only subclasses of read only objects should ever access, and the "friend" JPA implementation classes. The general public should forget it exists until told otherwise in the modifiable subclass that provides appropriate multi-threaded setters.
	 *
	 *	Set the byte array for the key to a copy of the byte array a starting at the offset o for the length l. If a is null, set the key data to zeroes.  We want the KeyHash to be immutable so this method shouldn't even exist, but it is necessary for JPA. This is the only code that should use this method.
	 *
	 *	@param a The byte array to use for the update.  If it is null, then the key data is set to zeroes.
	 *	@param o The offset into the array a
	 *	@param l The number of bytes to copy from array a
	 */
	@JSExport
	public void setBytes(byte[] a, int o, int l);
}
