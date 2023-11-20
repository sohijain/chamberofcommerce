package com.bitcot.chamberofcommerce.models.gson

import com.google.gson.annotations.SerializedName

data class CreatePaymentPlanData(
    @SerializedName("_id"                         ) var Id                       : String?      = null,
    @SerializedName("status"                      ) var status                   : Int?         = null,
    @SerializedName("active"                      ) var active                   : Int?         = null,
    @SerializedName("created_at"                  ) var createdAt                : String?      = null,
    @SerializedName("updated_at"                  ) var updatedAt                : String?      = null,
    @SerializedName("deleted_at"                  ) var deletedAt                : String?      = null,
    @SerializedName("is_deleted"                  ) var isDeleted                : Int?         = null,
    @SerializedName("membership_benefits_plan_id" ) var membershipBenefitsPlanId : String?      = null,
    @SerializedName("stripe_subscription_id"      ) var stripeSubscriptionId     : String?      = null,
    @SerializedName("stripe_payment_intent_id"    ) var stripePaymentIntentId    : String?      = null,
    @SerializedName("current_period_start"        ) var currentPeriodStart       : String?      = null,
    @SerializedName("current_period_end"          ) var currentPeriodEnd         : String?      = null,
    @SerializedName("latest_receipt"              ) var latestReceipt            : String?      = null,
    @SerializedName("ios_plan_sku"                ) var iosPlanSku               : String?      = null,
    @SerializedName("is_ios"                      ) var isIos                    : Int?         = null,
    @SerializedName("plan_type"                   ) var planType                 : Int?         = null,
    @SerializedName("amount"                      ) var amount                   : Int?         = null,
    @SerializedName("plan_details"                ) var planDetails              : PlanDetails? = PlanDetails(),
    @SerializedName("userRef"                     ) var userRef                  : UserRef?     = UserRef()

)

data class PlanDetails (

    @SerializedName("_id"                     ) var Id                   : String?               = null,
    @SerializedName("offers"                  ) var offers               : Int?                  = null,
    @SerializedName("plan_type"               ) var planType             : Int?                  = null,
    @SerializedName("plan_payment_type"       ) var planPaymentType      : Int?                  = null,
    @SerializedName("business"                ) var business             : Int?                  = null,
    @SerializedName("active"                  ) var active               : Int?                  = null,
    @SerializedName("description"             ) var description          : String?               = null,
    @SerializedName("title"                   ) var title                : String?               = null,
    @SerializedName("plan_points"             ) var planPoints           : ArrayList<PlanPoints> = arrayListOf(),
    @SerializedName("stripe_product_price_id" ) var stripeProductPriceId : String?               = null,
    @SerializedName("price"                   ) var price                : Int?                  = null,
    @SerializedName("name"                    ) var name                 : String?               = null,
    @SerializedName("events"                  ) var events               : Int?                  = null

)
data class UserRef (

    @SerializedName("_firestore" ) var Firestore : Firestore? = Firestore(),
    @SerializedName("_path"      ) var Path      : Path?      = Path(),
 //   @SerializedName("_converter" ) var Converter : Converter? = Converter()

)
data class PlanPoints (

    @SerializedName("title" ) var title : String? = null,
    @SerializedName("order" ) var order : Int?    = null

)
data class Firestore (

    @SerializedName("projectId" ) var projectId : String? = null

)
data class Path (

    @SerializedName("segments" ) var segments : ArrayList<String> = arrayListOf()

)
/*
data class Converter (


)*/
