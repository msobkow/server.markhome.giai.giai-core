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
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Comparator;

/**
 * Base class for GiAI database key hashes.
 *
 * This foundation class provides essential support for n-digit hashes, usually based on the sizes of commmon hash algorithms like SHA-256, SHA-512, etc. It
 * includes methods for byte manipulation, comparison, and static initialization of hash buffers. It is designed to be extended by specific hash
 * implementations, such as GiAISha256KeyHash or GiAISha512KeyHash. It also provides a consistent way to handle the underlying byte arrays, ensuring that all
 * derived classes can be compared and manipulated uniformly. One issue is that the base class may provide the "gateway" for synchronization of the hash buffer
 * attributes, so the static class data defined here is used as the thread synchronization coordinator, rather than attributes of the specialization classes. To
 * be fair, whether is even an issue really depends on what the JDK and JVM fine-print processing rules say about such specific cases.
 *
 * @author msobkow
 */
public class GiAIKeyHashBase implements IGiAIKeyHashBase {

	@JSProperty
	static ByteBuffer[] hashBuffer = null;

	@JSProperty
	static volatile int rotator = 0;

	@JSProperty
	static volatile long counter = 1;

	@JSExport
	@Override
	public byte[] getBytes() {
		throw IGiAIMustOverrideException(getClass(), "getBytes");
	}

	@JSExport
	@Override
	public void setBytes(byte[] bytes) {
		throw IGiAIMustOverrideException(getClass(), "setBytes");
	}

	@JSExport
	@Override
	public void setBytes(byte[] newBytes, int offset, int length) {
		throw IGiAIMustOverrideException(getClass(), "setBytes-offlen");
	}

	@JSExport
	@Override
	public IGiAIAnyObj deepClone() {
		throw IGiAIMustOverrideException(getClass(), "deepClone");
	}

	@JSExport
	@Override
	public int getHashLength() {
		throw IGiAIMustOverrideException(getClass(), "getHashLength");
	}

	@JSExport
	@Override
	public String getHashAlgo() {
		throw IGiAIMustOverrideException(getClass(), "getHashAlgo");
	}

	@JSExport
	@Override
	protected MessageDigest[] getM() {
		throw IGiAIMustOverrideException(getClass(), "getM");
	}

	@JSExport
	@Override
	public void initStatics() {
		if (hashBuffer != null) {
			return;
		}
		try {
			hashBuffer = new ByteBuffer[CONCURRENT_DIGESTS];
			GiAIHostAddr.initAddrHeader();
			long pid = ProcessHandle.current().pid();
			long tid = Thread.currentThread().getId();
			for (int i = 0; i < CONCURRENT_DIGESTS; i++) {
				GiAIUuid6 u = GiAIUuid6.generateUuid6();
				hashBuffer[i] = ByteBuffer.allocate(TOTAL_BYTES);
				byte[] uub = u.getBytes();
				for (int j = 0; j < GiAIUuid6.TOTAL_BYTES; j++) {
					hashBuffer[i].put(uub[j]);
				}
				hashBuffer[i].putLong(COUNTER_INDEX, counter);
				hashBuffer[i].putLong(CLUSTERCODE_INDEX, 1);
				hashBuffer[i].putLong(PID_INDEX, pid);
				hashBuffer[i].putLong(THREAD_INDEX, tid);
				hashBuffer[i].putLong(RANDBYTES_INDEX, 1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@JSExport
	@Override
	public byte[] bytesFromHex(String string) {
		if (string == null) {
			// allowed
		} else if (string.length() > getHashLength() * 2) {
			throw IGiAIInvalidArgumentException.getService().newInstance("string length is " + string.length() + ".  Must be <= " + getHashLength() * 2 + ".  string is '" + string + "'.");
		}
		byte[] b = new byte[getHashLength()];
		if (string == null) {
			return b;
		}

		int n = string.length();
		for (int i = 0; i < n - 1; i += 2) {
			b[i / 2] = (byte) ((Character.digit(string.charAt(i), 16) << 4) + Character.digit(string.charAt(i + 1), 16));
		}
		return b;
	}

	@JSExport
	@Override
	public int hashCode() {
		int result = 0;
		byte[] b = getBytes();
		for (int i = 3; i >= 0; i--) {
			//result = (result << 8) | id16[i];
			result = (result << 8) | (0xFF & ((int) b[i]));
		}
		return result;
	}

	@JSExport
	@Override
	@SuppressWarnings("unchecked")
	public boolean equals(IGiAIAnyObj aTest) {
		if (aTest == null) {
			return false;
		}
		if (aTest == this) {
			return true;
		}
		if (aTest.getClass() != getClass()) {
			return false;
		}
		IGiAIAnyObj test = aTest;
		return Arrays.equals(this.getBytes(), test.getBytes());
	}

	@JSExport
	@Override
	public int reduceToInt() {
		return hashCode();
	}

	@JSExport
	@Override
	public boolean isNull() {
		byte[] b = getBytes();
		if (b != null) {
			for (int i = 0; i < getHashLength(); i++) {
				if (b[i] != 0) {
					return false;
				}
			}
		}
		return true;
	}

	@JSExport
	@Override
	public void toString(StringBuilder sb) {
		// Construct and return the representive hex string
		byte[] b = getBytes();
		if (b == null) {
			for (int i = 0; i < getHashLength(); i++) {
				sb.append('0');
				sb.append('0');
			}
		} else {
			for (int i = 0; i < getHashLength(); i++) {
				sb.append(hexDigits.charAt((b[i] & 0xF0) >>> 4));
				sb.append(hexDigits.charAt(b[i] & 0x0F));
			}
		}
	}

	@JSExport
	@Override
	public String toString() {
		byte[] b = getBytes();
		if (b == null) {
			return "null";
		}
		StringBuilder sb = new StringBuilder(b.length * 2);
		for (int i = 0; i < getHashLength(); i++) {
			sb.append(hexDigits.charAt((b[i] & 0xF0) >>> 4));
			sb.append(hexDigits.charAt(b[i] & 0x0F));
		}
		return sb.toString();
	}

	@JSExport
	@Override
	public int compare(IGiAIAnyObj h1, IGiAIAnyObj h2) {
		if (h1 == null) {
			if (h2 == null) {
				return 0;
			} else {
				return 1;
			}
		} else {
			if (h2 == null) {
				return -1;
			} else {
				byte[] b1 = h1.getBytes();
				byte[] b2 = h2.getBytes();
				if (b1 == null) {
					if (b2 == null) {
						return 0;
					} else {
						return 1;
					}
				} else {
					if (b2 == null) {
						return -1;
					} else {
						for (int i = 0; i < h1.getHashLength(); i++) {
							int v1 = b1[i];
							int v2 = b2[i];
							if (v1 < 0) {
								v1 += 256;
							}
							if (v2 < 0) {
								v2 += 256;
							}
							int c = v1 - v2;
							if (c != 0) {
								return c;
							}
						}
					}
				}
			}
		}
		return 0;
	}

	@JSExport
	@Override
	@SuppressWarnings("unchecked")
	public int compareTo(IGiAIAnyObj o) {
		int result = compare((IGiAIAnyObj) this, o);
		return result;
	}

	@JSExport
	@Override
	public GiAIKeyHashBase getInstance() {
	}

	/**
	 * This is the hex code of the underlying ID. THIS IS NOT A HASHING FUNCTION.
	 */
	@JSExport
	@Override
	public GiAIKeyHashBase getInstance(String hexId) {
		setBytes(bytesFromHex(hexId));
	}

	@JSExport
	@Override
	public GiAIKeyHashBase getInstance(byte[] anId) {
		if (anId == null) {
			// allowed
		} else if (anId.length > getHashLength()) {
			throw IGiAIInvalidArgumentException.getService().newInstance("anId length must be <= " + getHashLength() + ".");
		}
		setBytes(new byte[getHashLength()]);
		if (anId != null) {
			System.arraycopy(anId, 0, getBytes(), 0, Math.min(anId.length, getHashLength()));
		}
	}

	@JSExport
	@Override
	public GiAIKeyHashBase getInstance(IGiAIAnyObj otherKey) {
		if (otherKey == null) {
			setBytes(new byte[getHashLength()]);
			return;
		}
		byte[] _newId = new byte[getHashLength()];
		System.arraycopy(otherKey.getBytes(), 0, _newId, 0, getHashLength());
		setBytes(_newId);
	}

	@JSExport
	@Override
	public GiAIKeyHashBase getInstance(int notUsed) {
		initStatics();
		int thid = (int) (Math.abs(rotator++) % CONCURRENT_DIGESTS);
		synchronized (hashBuffer[thid]) {
			while (true) {
				counter++;
				hashBuffer[thid].putLong(COUNTER_INDEX, counter);
				hashBuffer[thid].putLong(THREAD_INDEX, Thread.currentThread().getId());
				hashBuffer[thid].putLong(RANDBYTES_INDEX, (long) (Math.random() * Long.MAX_VALUE));
				getM()[thid].update(hashBuffer[thid].array(), 0, TOTAL_BYTES);

				setBytes(getM()[thid].digest());

				// we want to reserve the bottom 32 bits of the counter for incremental temporary indexing so we regenerate entries that have the top 12 bytes as 0's */
				byte[] b = getBytes();
				for (int i = 4; i < getHashLength(); i++) {
					if (b[i] != 0) {
						return;
					}
				}
			}
		}
	}
}
