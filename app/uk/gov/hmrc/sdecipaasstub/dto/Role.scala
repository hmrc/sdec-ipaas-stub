/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.sdecipaasstub.dto

/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import play.api.libs.json.*

enum Role {
  case SDEC_VCSO_FileExchange_User
  case SDEC_ChildBenefits_FileExchange_User
  case SDEC_FileExchange_Audit
  case Undefined
}

object Role {
  def parseRole(value: String): Role =
    Role.values.find(_.toString.equalsIgnoreCase(value)).getOrElse(Undefined)

  given Format[Role] = Format(
    Reads {
      case JsString(value) =>
        JsSuccess(parseRole(value))

      case _ =>
        JsError("Role must be a string")
    },
    Writes(role => JsString(role.toString))
  )
}
