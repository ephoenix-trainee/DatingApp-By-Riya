package com.dating.ui.common.adapter

import android.app.Activity
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Filter
import android.widget.Filterable
import androidx.appcompat.widget.AppCompatTextView
import com.dating.R
import com.dating.data.model.lookup.CommonKeyValue
import java.util.Locale

class DropDownAdapter(
    private val mContext: Activity,
    cities: List<CommonKeyValue>
) :
    ArrayAdapter<CommonKeyValue>(mContext, R.layout.list_item_dropdown, cities), Filterable {
    private val city: MutableList<CommonKeyValue> = ArrayList(cities)
    private var allCities: List<CommonKeyValue> = ArrayList(cities)

    override fun getCount(): Int {
        return city.size
    }

    override fun getItem(position: Int): CommonKeyValue {
        return city[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var convertView = convertView
        if (convertView == null) {
            val inflater = mContext.layoutInflater
            convertView = inflater.inflate(R.layout.list_item_dropdown, parent, false)
        }
        try {
            val city: CommonKeyValue = getItem(position)
            val cityAutoCompleteView =
                convertView!!.findViewById<View>(R.id.tvItem) as AppCompatTextView
            cityAutoCompleteView.text = city.text
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return convertView!!
    }

    override fun getFilter(): Filter {
        return object : Filter() {
            override fun convertResultToString(resultValue: Any): String {
                return (resultValue as CommonKeyValue).value
            }

            override fun performFiltering(constraint: CharSequence?): FilterResults {
                val filterResults = FilterResults()
                if (constraint != null) {
                    val citySuggestion: MutableList<CommonKeyValue> = ArrayList()
                    for (city in allCities) {
                        if (city.value.lowercase(Locale.getDefault())
                                .startsWith(constraint.toString().lowercase(Locale.getDefault()))
                        ) {
                            citySuggestion.add(city)
                        }
                    }
                    filterResults.values = citySuggestion
                    filterResults.count = citySuggestion.size
                }
                return filterResults
            }

            override fun publishResults(
                constraint: CharSequence?,
                results: FilterResults
            ) {
                city.clear()
                if (results.count > 0) {
                    for (result in results.values as List<*>) {
                        if (result is CommonKeyValue) {
                            city.add(result)
                        }
                    }
                    notifyDataSetChanged()
                } else if (constraint == null) {
                    city.addAll(allCities)
                    notifyDataSetInvalidated()
                }
            }
        }
    }
}